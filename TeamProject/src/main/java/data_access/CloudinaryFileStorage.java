package data_access;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import use_case.manage_attachments.add_attachment.FileStorageGateway;
import use_case.manage_attachments.add_attachment.StorageException;
import use_case.manage_attachments.add_attachment.StoredFile;

/**
 * Provides file storage services using Cloudinary.
 *
 * <p>Uses the project’s public unsigned upload preset.
 */

public class CloudinaryFileStorage implements FileStorageGateway {
  private final Cloudinary cloudinary;
  private static final String CLOUD_NAME = "zuoa64fu";
  private static final String UPLOAD_PRESET = "collaborative_todo_upload";
  /**
   * Initializes the Cloudinary file storage service.
   *
   * @throws IllegalStateException if the project cloud name is not configured
   */
  public CloudinaryFileStorage() {
    if (CLOUD_NAME.startsWith("REPLACE_")) {
      throw new IllegalStateException("Project upload preset is not configured.");
    }
    this.cloudinary = new Cloudinary(ObjectUtils.asMap("cloud_name", CLOUD_NAME, "secure", true));
  }
  /**
   * Uploads a file to the specified Cloudinary folder.
   *
   * @param file the file to upload
   * @param folder the destination folder
   * @return the metadata of the uploaded file
   * @throws StorageException if the upload fails
   */

  @Override
  public StoredFile upload(File file, String folder) {
    try {
      final Map<?, ?> result = cloudinary.uploader().unsignedUpload(file, UPLOAD_PRESET,
              ObjectUtils.asMap("resource_type", "auto"));
      return new StoredFile(
              (String) result.get("secure_url"),
              (String) result.get("public_id"),
              (String) result.get("resource_type"),
              ((Number) result.get("bytes")).longValue());
    } catch (IOException | RuntimeException e) {
      throw new StorageException("Cloudinary upload failed", null);
    }
  }

  /**
   * Deletes a stored file from Cloudinary.
   *
   * @param publicId the unique identifier of the stored file
   * @param resourceType the resource type of the stored file
   * @throws StorageException if the deletion operation throws an exception
   */
  @Override
  public void delete(String publicId, String resourceType) {
    // Unsigned clients cannot destroy assets. Cleanup requires an authorized administrator.
    throw new StorageException("Cloudinary cleanup requires an administrator.", null);
  }
}
