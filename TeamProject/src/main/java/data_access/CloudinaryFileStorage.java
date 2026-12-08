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
 * <p>Requires the CLOUDINARY_URL environment variable to be configured.
 */
public class CloudinaryFileStorage implements FileStorageGateway {
  private final Cloudinary cloudinary;

  /**
   * Initializes the Cloudinary file storage service.
   *
   * @throws IllegalStateException if CLOUDINARY_URL is not configured
   */
  public CloudinaryFileStorage() {
    if (System.getenv("CLOUDINARY_URL") == null) {
      throw new IllegalStateException("Set the CLOUDINARY_URL environment variable.");
    }
    this.cloudinary = new Cloudinary();     // reads CLOUDINARY_URL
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
      final Map<?, ?> result = cloudinary.uploader().upload(file,
          ObjectUtils.asMap("resource_type", "auto", "folder", folder));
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
    try {
      cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("resource_type", resourceType));
    } catch (IOException | RuntimeException e) {
      throw new StorageException("Cloudinary delete failed", null);
    }
  }
}
