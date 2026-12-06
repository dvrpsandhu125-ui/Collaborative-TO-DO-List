package data_access;

import entity.Attachment;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileAttachmentDataAccessObjectTest {

    @TempDir
    Path tempDir;

    private String file() { return tempDir.resolve("attachments.csv").toString(); }

    private static Attachment attachment(int taskId, String groupId, String fileName) {
        return new Attachment(taskId, groupId, fileName, "https://res.example.com/" + fileName,
                "todo/" + groupId + "/" + fileName, "image", 1234L, "alice");
    }

    @Test
    void missingFileStartsEmptyTest() {
        final FileAttachmentDataAccessObject dao = new FileAttachmentDataAccessObject(file());

        assertTrue(dao.getByTaskId(1).isEmpty());
        assertTrue(dao.getByGroupId("g").isEmpty());
    }

    @Test
    void savedAttachmentSurvivesRestartTest() {
        new FileAttachmentDataAccessObject(file()).save(attachment(3, "g1", "plan.pdf"));

        final List<Attachment> loaded = new FileAttachmentDataAccessObject(file()).getByTaskId(3);

        assertEquals(1, loaded.size());
        final Attachment a = loaded.get(0);
        assertEquals(3, a.getTaskId());
        assertEquals("g1", a.getGroupId());
        assertEquals("plan.pdf", a.getFileName());
        assertEquals("https://res.example.com/plan.pdf", a.getUrl());
        assertEquals("todo/g1/plan.pdf", a.getPublicId());
        assertEquals("image", a.getResourceType());
        assertEquals(1234L, a.getSizeBytes());
        assertEquals("alice", a.getUploadedBy());
    }

    @Test
    void fileNameWithCommaAndQuoteSurvivesTest() {
        new FileAttachmentDataAccessObject(file()).save(attachment(1, "g1", "receipt, \"final\".pdf"));

        assertEquals("receipt, \"final\".pdf", new FileAttachmentDataAccessObject(file()).getByTaskId(1).get(0).getFileName());
    }

    @Test
    void lookupsFilterByTaskAndGroupTest() {
        final FileAttachmentDataAccessObject dao = new FileAttachmentDataAccessObject(file());
        dao.save(attachment(1, "g1", "a.png"));
        dao.save(attachment(1, "g1", "b.png"));
        dao.save(attachment(2, "g1", "c.png"));
        dao.save(attachment(9, "g2", "d.png"));

        assertEquals(2, dao.getByTaskId(1).size());
        assertEquals(3, dao.getByGroupId("g1").size());
        assertEquals(1, dao.getByGroupId("g2").size());
        assertTrue(dao.getByTaskId(99).isEmpty());
    }

    @Test
    void unwritableLocationThrowsAndKeepsMemoryConsistentTest() {
        final FileAttachmentDataAccessObject dao = new FileAttachmentDataAccessObject(
                tempDir.resolve("missing-folder").resolve("attachments.csv").toString());

        assertThrows(RuntimeException.class, () -> dao.save(attachment(1, "g1", "a.png")));
        assertTrue(dao.getByTaskId(1).isEmpty());
    }
}
