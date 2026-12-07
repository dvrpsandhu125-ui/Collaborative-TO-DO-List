package use_case.manage_attachments.add_attachment;

import use_case.manage_attachments.AttachmentDataAccessInterface;
import use_case.create_edit_group.GroupDataAccessInterface;
import data_access.InMemoryAttachmentDataAccessObject;
import data_access.InMemoryGroupDataAccessObject;
import entity.Attachment;
import entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AddAttachmentInteractorTest {

    private static class FakeStorage implements FileStorageGateway {
        int uploads = 0;
        int deletes = 0;
        boolean failUpload = false;

        @Override
        public StoredFile upload(File file, String folder) {
            uploads++;
            if (failUpload) {
                throw new StorageException("boom", null);
            }
            return new StoredFile("https://example.com/" + file.getName(), "id-" + uploads, "image", file.length());
        }

        @Override
        public void delete(String publicId, String resourceType) { deletes++; }
    }

    private static class RecordingPresenter implements AddAttachmentOutputBoundary {
        AddAttachmentOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(AddAttachmentOutputData outputData) { success = outputData; }

        @Override
        public void prepareFailView(String errorMessage) { failure = errorMessage; }
    }

    @TempDir
    Path tempDir;

    private GroupDataAccessInterface groups;
    private AttachmentDataAccessInterface attachments;
    private FakeStorage storage;
    private RecordingPresenter presenter;
    private AddAttachmentInteractor interactor;
    private String groupId;

    @BeforeEach
    void setUp() {
        final Group group = new Group("Study", "alice");
        groupId = group.getId();
        groups = new InMemoryGroupDataAccessObject();
        groups.save(group);
        attachments = new InMemoryAttachmentDataAccessObject();
        storage = new FakeStorage();
        presenter = new RecordingPresenter();
        interactor = build(attachments);
    }

    private AddAttachmentInteractor build(AttachmentDataAccessInterface attachmentDao) {
        // task 1 belongs to the group; any other task id does not exist
        final TaskLookupInterface tasks = taskId -> taskId == 1 ? groupId : null;
        return new AddAttachmentInteractor(tasks, groups, attachmentDao, storage, presenter);
    }

    private File file(String name, int bytes) throws IOException {
        final Path path = tempDir.resolve(name);
        Files.write(path, new byte[bytes]);
        return path.toFile();
    }

    @Test
    void successTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        assertEquals("plan.pdf", presenter.success.getFileName());
        assertEquals("https://example.com/plan.pdf", presenter.success.getUrl());
        final List<Attachment> saved = attachments.getByTaskId(1);
        assertEquals(1, saved.size());
        assertEquals("alice", saved.get(0).getUploadedBy());
        assertEquals("id-1", saved.get(0).getPublicId());
    }

    @Test
    void taskNotFoundTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 99, file("plan.pdf", 100)));

        assertEquals("Task not found.", presenter.failure);
        assertEquals(0, storage.uploads);
    }

    @Test
    void requesterNotMemberTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("mallory", 1, file("plan.pdf", 100)));

        assertEquals("Only group members can add attachments.", presenter.failure);
        assertEquals(0, storage.uploads);
    }

    @Test
    void fileMissingTest() {
        interactor.execute(new AddAttachmentInputData("alice", 1, tempDir.resolve("nope.pdf").toFile()));

        assertEquals("File not found.", presenter.failure);
        assertEquals(0, storage.uploads);
    }

    @Test
    void nullFileTest() {
        interactor.execute(new AddAttachmentInputData("alice", 1, null));

        assertEquals("File not found.", presenter.failure);
    }

    @Test
    void fileTooLargeTest() throws IOException {
        final int tooBig = (int) AddAttachmentInteractor.MAX_FILE_BYTES + 1;
        interactor.execute(new AddAttachmentInputData("alice", 1, file("big.pdf", tooBig)));

        assertEquals("File is too large (max 10 MB).", presenter.failure);
        assertEquals(0, storage.uploads);
    }

    @Test
    void fileTypeNotAllowedTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 1, file("virus.exe", 100)));

        assertEquals("File type not allowed.", presenter.failure);
        assertEquals(0, storage.uploads);
    }

    @Test
    void extensionIsCaseInsensitiveTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 1, file("PHOTO.JPG", 100)));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
    }

    @Test
    void attachmentLimitTest() throws IOException {
        for (int i = 0; i < AddAttachmentInteractor.MAX_ATTACHMENTS_PER_TASK; i++) {
            interactor.execute(new AddAttachmentInputData("alice", 1, file("f" + i + ".txt", 10)));
        }
        presenter.success = null;
        presenter.failure = null;

        interactor.execute(new AddAttachmentInputData("alice", 1, file("extra.txt", 10)));

        assertNull(presenter.success);
        assertEquals("A task can have at most 5 attachments.", presenter.failure);
        assertEquals(5, attachments.getByTaskId(1).size());
    }

    @Test
    void uploadFailureSavesNothingTest() throws IOException {
        storage.failUpload = true;

        interactor.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));

        assertNull(presenter.success);
        assertEquals("Upload failed. Please try again.", presenter.failure);
        assertTrue(attachments.getByTaskId(1).isEmpty());
    }

    @Test
    void saveFailureDeletesUploadedFileTest() throws IOException {
        final AttachmentDataAccessInterface failingDao = new AttachmentDataAccessInterface() {
            @Override
            public void save(Attachment attachment) { throw new RuntimeException("db down"); }

            @Override
            public List<Attachment> getByTaskId(int taskId) { return new java.util.ArrayList<>(); }

            @Override
            public List<Attachment> getByGroupId(String groupId) { return new java.util.ArrayList<>(); }
        };

        build(failingDao).execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));

        assertNull(presenter.success);
        assertEquals("The attachment could not be saved. Please try again.", presenter.failure);
        assertEquals(1, storage.uploads);
        assertEquals(1, storage.deletes);       // uploaded file cleaned up
    }
    @Test
    void sameFileNameOnTheSameTaskIsRejectedTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));
        presenter.success = null;

        interactor.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));

        assertNull(presenter.success);
        assertEquals("\"plan.pdf\" is already attached to this task.", presenter.failure);
        assertEquals(1, attachments.getByTaskId(1).size());
        assertEquals(1, storage.uploads);               // the duplicate was never uploaded
    }

    @Test
    void duplicateCheckIgnoresCaseTest() throws IOException {
        interactor.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));
        presenter.success = null;

        final Path other = tempDir.resolve("other");
        Files.createDirectory(other);
        Files.write(other.resolve("PLAN.PDF"), new byte[10]);
        interactor.execute(new AddAttachmentInputData("alice", 1, other.resolve("PLAN.PDF").toFile()));

        assertNull(presenter.success);
        assertEquals("\"PLAN.PDF\" is already attached to this task.", presenter.failure);
    }

    @Test
    void sameFileNameOnAnotherTaskIsAllowedTest() throws IOException {
        final TaskLookupInterface twoTasks = taskId -> taskId <= 2 ? groupId : null;
        final AddAttachmentInteractor both = new AddAttachmentInteractor(twoTasks, groups, attachments, storage, presenter);

        both.execute(new AddAttachmentInputData("alice", 1, file("plan.pdf", 100)));
        both.execute(new AddAttachmentInputData("alice", 2, file("plan.pdf", 100)));

        assertNull(presenter.failure);
        assertEquals(1, attachments.getByTaskId(1).size());
        assertEquals(1, attachments.getByTaskId(2).size());
    }

}
