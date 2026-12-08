package data_access;

import java.io.File;
import use_case.manage_attachments.add_attachment.FileStorageGateway;
import use_case.manage_attachments.add_attachment.StorageException;
import use_case.manage_attachments.add_attachment.StorageUnavailableException;
import use_case.manage_attachments.add_attachment.StoredFile;

/**
 * Used when Cloudinary is not configured, so the app still starts and attaching reports a failure.
 */
public class UnavailableFileStorage implements FileStorageGateway {

  private final String reason;

  /**
   * Constructs an unavailable file storage instance.
   *
   * @param reason the reason why file storage is unavailable
   */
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
