package use_case.manage_attachments.export_group_files;

import java.io.File;

public class ExportGroupFilesInputData {
    private final String requesterUsername;
    private final String groupId;
    private final File destination;

    public ExportGroupFilesInputData(String requesterUsername, String groupId, File destination) {
        this.requesterUsername = requesterUsername;
        this.groupId = groupId;
        this.destination = destination;
    }

    public String getRequesterUsername() { return requesterUsername; }
    public String getGroupId() { return groupId; }
    public File getDestination() { return destination; }
}

