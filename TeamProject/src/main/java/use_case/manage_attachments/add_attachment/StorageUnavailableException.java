package use_case.manage_attachments.add_attachment;

/**
 * Indicates that the file storage service is not configured or available
 * on the current computer.
 */
public class StorageUnavailableException extends StorageException {
  /**
   * Creates a StorageUnavailableException with the specified error message.
   *
   * @param message the description of why the storage service is unavailable
   */
  public StorageUnavailableException(String message) {
    super(message, null);
  }
}