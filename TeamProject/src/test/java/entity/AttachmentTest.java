package entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AttachmentTest {

    @Test
    void gettersReturnWhatWasGivenTest() {
        final Attachment a = new Attachment(7, "g1", "plan.pdf", "https://x/plan.pdf",
                "todo/g1/plan", "image", 2048L, "alice");

        assertEquals(7, a.getTaskId());
        assertEquals("g1", a.getGroupId());
        assertEquals("plan.pdf", a.getFileName());
        assertEquals("https://x/plan.pdf", a.getUrl());
        assertEquals("todo/g1/plan", a.getPublicId());
        assertEquals("image", a.getResourceType());
        assertEquals(2048L, a.getSizeBytes());
        assertEquals("alice", a.getUploadedBy());
    }
}