package use_case.manage_attachments.export_group_files;

import data_access.InMemoryAttachmentDataAccessObject;
import data_access.InMemoryGroupDataAccessObject;
import entity.Attachment;
import entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.junit.jupiter.api.Assertions.*;

class ExportGroupFilesInteractorTest {

    private static class RecordingPresenter implements ExportGroupFilesOutputBoundary {
        ExportGroupFilesOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(ExportGroupFilesOutputData outputData) { success = outputData; }

        @Override
        public void prepareFailView(String errorMessage) { failure = errorMessage; }
    }

    /** Serves canned bytes per URL; a URL that is not registered fails. */
    private static class FakeDownloader implements FileDownloader {
        final Map<String, byte[]> files = new HashMap<>();

        @Override
        public byte[] download(String url) throws IOException {
            final byte[] data = files.get(url);
            if (data == null) {
                throw new IOException("404");
            }
            return data;
        }
    }

    @TempDir
    Path tempDir;

    private InMemoryGroupDataAccessObject groups;
    private InMemoryAttachmentDataAccessObject attachments;
    private FakeDownloader downloader;
    private RecordingPresenter presenter;
    private ExportGroupFilesInteractor interactor;
    private String groupId;
    private File zipFile;

    @BeforeEach
    void setUp() {
        final Group group = new Group("Study", "alice");
        groupId = group.getId();
        groups = new InMemoryGroupDataAccessObject();
        groups.save(group);
        attachments = new InMemoryAttachmentDataAccessObject();
        downloader = new FakeDownloader();
        presenter = new RecordingPresenter();
        interactor = new ExportGroupFilesInteractor(groups, attachments, downloader, presenter);
        zipFile = tempDir.resolve("out.zip").toFile();
    }

    private void addAttachment(int taskId, String fileName, String url, String content) {
        attachments.save(new Attachment(taskId, groupId, fileName, url, "pid-" + url, "raw", 1, "alice"));
        if (content != null) {
            downloader.files.put(url, content.getBytes(StandardCharsets.UTF_8));
        }
    }

    private List<String> entryNames() throws IOException {
        final List<String> names = new ArrayList<>();
        try (ZipFile zip = new ZipFile(zipFile)) {
            for (java.util.Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                names.add(e.nextElement().getName());
            }
        }
        return names;
    }

    private String entryText(String name) throws IOException {
        try (ZipFile zip = new ZipFile(zipFile)) {
            return new String(zip.getInputStream(zip.getEntry(name)).readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void successTest() throws IOException {
        addAttachment(1, "plan.txt", "u1", "plan content");
        addAttachment(2, "ticket.txt", "u2", "ticket content");

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        assertEquals(2, presenter.success.getExportedCount());
        assertEquals(0, presenter.success.getSkippedCount());
        assertEquals(zipFile.getPath(), presenter.success.getDestinationPath());
        assertEquals(java.util.Arrays.asList("task1/plan.txt", "task2/ticket.txt"), entryNames());
        assertEquals("plan content", entryText("task1/plan.txt"));
        assertEquals("ticket content", entryText("task2/ticket.txt"));
    }

    @Test
    void duplicateNamesInOneTaskAreKeptTest() throws IOException {
        addAttachment(1, "plan.txt", "u1", "first");
        addAttachment(1, "plan.txt", "u2", "second");

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertEquals(java.util.Arrays.asList("task1/plan.txt", "task1/plan (2).txt"), entryNames());
        assertEquals("second", entryText("task1/plan (2).txt"));
    }

    @Test
    void unsafeFileNameIsSanitizedTest() throws IOException {
        addAttachment(1, "..\\evil/..:name.txt", "u1", "x");

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertNull(presenter.failure);
        for (String name : entryNames()) {
            assertTrue(name.startsWith("task1/"));
            assertFalse(name.substring("task1/".length()).contains("/"));
            assertFalse(name.contains("\\"));
        }
    }

    @Test
    void failedDownloadIsSkippedTest() throws IOException {
        addAttachment(1, "good.txt", "u1", "ok");
        addAttachment(1, "gone.txt", "u2", null);       // not downloadable

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertNull(presenter.failure);
        assertEquals(1, presenter.success.getExportedCount());
        assertEquals(1, presenter.success.getSkippedCount());
        assertEquals(java.util.Collections.singletonList("task1/good.txt"), entryNames());
    }

    @Test
    void allDownloadsFailTest() {
        addAttachment(1, "gone.txt", "u1", null);

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertNull(presenter.success);
        assertEquals("None of the files could be downloaded. Please try again.", presenter.failure);
        assertFalse(zipFile.exists());
    }

    @Test
    void noAttachmentsTest() {
        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertEquals("This group has no attachments.", presenter.failure);
        assertFalse(zipFile.exists());
    }

    @Test
    void onlyThisGroupsFilesAreExportedTest() throws IOException {
        addAttachment(1, "mine.txt", "u1", "mine");
        attachments.save(new Attachment(7, "other-group", "theirs.txt", "u9", "pid", "raw", 1, "bob"));
        downloader.files.put("u9", "theirs".getBytes(StandardCharsets.UTF_8));

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, zipFile));

        assertEquals(java.util.Collections.singletonList("task1/mine.txt"), entryNames());
    }

    @Test
    void groupNotFoundTest() {
        interactor.execute(new ExportGroupFilesInputData("alice", "no-such-group", zipFile));

        assertEquals("Group not found.", presenter.failure);
    }

    @Test
    void requesterNotMemberTest() {
        addAttachment(1, "plan.txt", "u1", "x");

        interactor.execute(new ExportGroupFilesInputData("mallory", groupId, zipFile));

        assertEquals("Only group members can download group files.", presenter.failure);
        assertFalse(zipFile.exists());
    }

    @Test
    void invalidDestinationTest() {
        addAttachment(1, "plan.txt", "u1", "x");

        interactor.execute(new ExportGroupFilesInputData("alice", groupId, null));
        assertEquals("Choose a valid place to save the ZIP file.", presenter.failure);

        presenter.failure = null;
        interactor.execute(new ExportGroupFilesInputData("alice", groupId, tempDir.toFile()));   // a folder
        assertEquals("Choose a valid place to save the ZIP file.", presenter.failure);

        presenter.failure = null;
        interactor.execute(new ExportGroupFilesInputData("alice", groupId,
                tempDir.resolve("missing-folder").resolve("out.zip").toFile()));
        assertEquals("Choose a valid place to save the ZIP file.", presenter.failure);
    }
}

