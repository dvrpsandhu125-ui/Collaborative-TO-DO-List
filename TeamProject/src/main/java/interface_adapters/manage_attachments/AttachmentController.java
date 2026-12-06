package interface_adapters.manage_attachments;

import use_case.manage_attachments.add_attachment.AddAttachmentInputBoundary;
import use_case.manage_attachments.add_attachment.AddAttachmentInputData;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInputBoundary;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInputData;

import java.io.File;

public class AttachmentController {
    private final AddAttachmentInputBoundary addAttachment;
    private final ExportGroupFilesInputBoundary exportGroupFiles;

    public AttachmentController(AddAttachmentInputBoundary addAttachment,
                                ExportGroupFilesInputBoundary exportGroupFiles) {
        this.addAttachment = addAttachment;
        this.exportGroupFiles = exportGroupFiles;
    }

    public void addAttachment(String username, int taskId, File file) {
        addAttachment.execute(new AddAttachmentInputData(username, taskId, file));
    }

    public void exportGroupFiles(String username, String groupId, File destination) {
        exportGroupFiles.execute(new ExportGroupFilesInputData(username, groupId, destination));
    }
}
