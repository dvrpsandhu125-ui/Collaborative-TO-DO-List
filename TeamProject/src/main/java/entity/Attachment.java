package entity;

public class Attachment {
    private final int taskId;
    private final String groupId;
    private final String fileName;
    private final String url;
    private final String publicId;
    private final String resourceType;
    private final long sizeBytes;
    private final String uploadedBy;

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

    public int getTaskId() { return taskId; }
    public String getGroupId() { return groupId; }
    public String getFileName() { return fileName; }
    public String getUrl() { return url; }
    public String getPublicId() { return publicId; }
    public String getResourceType() { return resourceType; }
    public long getSizeBytes() { return sizeBytes; }
    public String getUploadedBy() { return uploadedBy; }
}
