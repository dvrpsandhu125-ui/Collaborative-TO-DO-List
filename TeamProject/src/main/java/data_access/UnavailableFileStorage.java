package data_access;

import use_case.manage_attachments.add_attachment.FileStorageGateway;
import use_case.manage_attachments.add_attachment.StorageException;
import use_case.manage_attachments.add_attachment.StorageUnavailableException;
import use_case.manage_attachments.add_attachment.StoredFile;

import java.io.File;

/** Used when Cloudinary is not configured, so the app still starts and attaching reports a failure. */
public class UnavailableFileStorage implements FileStorageGateway {
    private final String reason;

    public UnavailableFileStorage(String reason) {
        this.reason = reason;
    }

    @Override
    public StoredFile upload(File file, String folder) {
        throw new StorageUnavailableException("File storage is unavailable: " + reason);
    }

    @Override
    public void delete(String publicId, String resourceType) {
        throw new StorageUnavailableException("File storage is unavailable: " + reason);
    }

}
