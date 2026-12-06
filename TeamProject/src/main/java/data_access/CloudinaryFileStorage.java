package data_access;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import use_case.manage_attachments.add_attachment.FileStorageGateway;
import use_case.manage_attachments.add_attachment.StorageException;
import use_case.manage_attachments.add_attachment.StoredFile;

import java.io.File;
import java.io.IOException;
import java.util.Map;

/** Needs the CLOUDINARY_URL environment variable: cloudinary://API_KEY:API_SECRET@CLOUD_NAME */
public class CloudinaryFileStorage implements FileStorageGateway {
    private final Cloudinary cloudinary;

    public CloudinaryFileStorage() {
        if (System.getenv("CLOUDINARY_URL") == null) {
            throw new IllegalStateException("Set the CLOUDINARY_URL environment variable.");
        }
        this.cloudinary = new Cloudinary();     // reads CLOUDINARY_URL
    }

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
            throw new StorageException("Cloudinary upload failed", e);
        }
    }

    @Override
    public void delete(String publicId, String resourceType) {
        try {
            cloudinary.uploader().destroy(publicId, ObjectUtils.asMap("resource_type", resourceType));
        } catch (IOException | RuntimeException e) {
            throw new StorageException("Cloudinary delete failed", e);
        }
    }
}
