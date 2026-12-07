package use_case.manage_attachments.add_attachment;

import java.io.File;

public interface FileStorageGateway {
  /**
   * @throws StorageException if the upload fails.
   */
  StoredFile upload(File file, String folder);

  /**
   * @throws StorageException if the delete fails.
   */
  void delete(String publicId, String resourceType);
}

