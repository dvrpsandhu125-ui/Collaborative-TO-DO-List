package use_case.manage_attachments.add_attachment;

import java.io.File;

public class AddAttachmentInputData {
    private final String requesterUsername;
    private final int taskId;
    private final File file;

    public AddAttachmentInputData(String requesterUsername, int taskId, File file) {
        this.requesterUsername = requesterUsername;
        this.taskId = taskId;
        this.file = file;
    }

    public String getRequesterUsername() { return requesterUsername; }
    public int getTaskId() { return taskId; }
    public File getFile() { return file; }
}

