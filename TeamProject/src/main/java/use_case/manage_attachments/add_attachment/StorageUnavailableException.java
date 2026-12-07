package use_case.manage_attachments.add_attachment;

/** The file storage service is not set up on this computer (for example no Cloudinary key). */
public class StorageUnavailableException extends StorageException {
    public StorageUnavailableException(String message) {
        super(message, null);
    }
}