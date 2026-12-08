package use_case.manage_attachments.add_attachment;

/**
 * Represents an exception that occurs during file storage operations.
 */
public class StorageException extends RuntimeException {

  /**
   * Creates a StorageException with the specified error message.
   *
   * @param message the description of the storage error
   * @param o an additional object associated with the exception
   */
  public StorageException(String message, Object o) {
    super(message, null);
  }
}
