package entity;

/**
 * Represents a file attachment associated with a task.
 *
 * <p>Stores file metadata, storage information, and the uploader's identifier.
 */
public class Attachment {
  private final int taskId;
  private final String groupId;
  private final String fileName;
  private final String url;
  private final String publicId;
  private final String resourceType;
  private final long sizeBytes;
  private final String uploadedBy;

  /**
   * Constructs an attachment with the specified file and task information.
   *
   * @param taskId the identifier of the associated task
   * @param groupId the identifier of the associated group
   * @param fileName the name of the attached file
   * @param url the URL used to access the file
   * @param publicId the public identifier of the stored file
   * @param resourceType the type of the stored resource
   * @param sizeBytes the size of the file in bytes
   * @param uploadedBy the identifier of the user who uploaded the file
   */
  public Attachment(int taskId, String groupId, String fileName, String url, String publicId,
                    String resourceType, long sizeBytes, String uploadedBy) {
    this.taskId = taskId;
    this.groupId = groupId;
    this.fileName = fileName;
    this.url = url;
    this.publicId = publicId;
    this.resourceType = resourceType;
    this.sizeBytes = sizeBytes;
    this.uploadedBy = uploadedBy;
  }

  public int getTaskId() {
    return taskId;
  }

  public String getGroupId() {
    return groupId;
  }

  public String getFileName() {
    return fileName;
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

  public String getUploadedBy() {
    return uploadedBy;
  }
}