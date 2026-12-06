package use_case.manage_attachments.add_attachment;

public class AddAttachmentOutputData {
    private final int taskId;
    private final String fileName;
    private final String url;

    public AddAttachmentOutputData(int taskId, String fileName, String url) {
        this.taskId = taskId;
        this.fileName = fileName;
        this.url = url;
    }

    public int getTaskId() { return taskId; }
    public String getFileName() { return fileName; }
    public String getUrl() { return url; }
}

