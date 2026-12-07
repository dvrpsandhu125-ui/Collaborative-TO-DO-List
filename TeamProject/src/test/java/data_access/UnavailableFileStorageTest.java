package data_access;

import org.junit.jupiter.api.Test;
import use_case.manage_attachments.add_attachment.StorageException;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class UnavailableFileStorageTest {

    @Test
    void uploadFailsWithTheReasonTest() {
        final UnavailableFileStorage storage = new UnavailableFileStorage("CLOUDINARY_URL is not set");

        final StorageException e = assertThrows(StorageException.class, () -> storage.upload(new File("a.pdf"), "todo/g"));
        assertTrue(e.getMessage().contains("CLOUDINARY_URL is not set"));
    }

    @Test
    void deleteFailsToo() {
        assertThrows(StorageException.class, () -> new UnavailableFileStorage("x").delete("id", "raw"));
    }
}
