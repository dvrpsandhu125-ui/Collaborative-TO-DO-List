package use_case.manage_attachments.add_attachment;

/**
 * What the storage service tells us about an uploaded file.
 */
public class StoredFile {
  private final String url;
  private final String publicId;
  private final String resourceType;
  private final long sizeBytes;

  /**
   * Creates a StoredFile containing the uploaded file's information.
   *
   * @param url the URL of the uploaded file
   * @param publicId the public identifier assigned to the file
   * @param resourceType the type of resource stored
   * @param sizeBytes the size of the uploaded file in bytes
   */
  public StoredFile(String url, String publicId, String resourceType, long sizeBytes) {
    this.url = url;
    this.publicId = publicId;
    this.resourceType = resourceType;
    this.sizeBytes = sizeBytes;
  }

  public String getUrl() {
    return url;
  }

  public String getPublicId() {
    return publicId;
  }

  public String getResourceType() {
    return resourceType;
  }

  public long getSizeBytes() {
    return sizeBytes;
  }
}
