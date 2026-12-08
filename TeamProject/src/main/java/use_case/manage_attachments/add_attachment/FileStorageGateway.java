package use_case.manage_attachments.add_attachment;

import java.io.File;

/**
 * Defines the gateway for uploading and deleting stored files.
 */

public interface FileStorageGateway {
  /**
   * Uploads a file to the configured storage service.
   *
   * @param file the file to upload
   * @param folder the destination folder for the uploaded file
   * @return information about the stored file
   * @throws StorageException if the upload fails
   */
  StoredFile upload(File file, String folder);

  /**
   * Deletes a file from the configured storage service.
   *
   * @param publicId the public identifier of the stored file
   * @param resourceType the type of resource being deleted
   * @throws StorageException if the delete fails
   */
  void delete(String publicId, String resourceType);
}

