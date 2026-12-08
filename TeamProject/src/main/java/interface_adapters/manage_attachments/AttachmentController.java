package interface_adapters.manage_attachments;

import java.io.File;
import use_case.manage_attachments.add_attachment.AddAttachmentInputBoundary;
import use_case.manage_attachments.add_attachment.AddAttachmentInputData;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInputBoundary;
import use_case.manage_attachments.export_group_files.ExportGroupFilesInputData;

/**
 * Controls attachment operations, including adding attachments and exporting group files.
 */
public class AttachmentController {
  private final AddAttachmentInputBoundary addAttachment;
  private final ExportGroupFilesInputBoundary exportGroupFiles;

  /**
   * Creates an AttachmentController.
   *
   * @param addAttachment the input boundary for adding attachments
   * @param exportGroupFiles the input boundary for exporting group files
   */
  public AttachmentController(AddAttachmentInputBoundary addAttachment,
                              ExportGroupFilesInputBoundary exportGroupFiles) {
    this.addAttachment = addAttachment;
    this.exportGroupFiles = exportGroupFiles;
  }

  /**
   * Adds an attachment to a task.
   *
   * @param username the username of the user adding the attachment
   * @param taskId the ID of the task receiving the attachment
   * @param file the file to attach
   */
  public void addAttachment(String username, int taskId, File file) {
    addAttachment.execute(new AddAttachmentInputData(username, taskId, file));
  }

  /**
   * Exports the files belonging to a group to a destination.
   *
   * @param username the username of the user requesting the export
   * @param groupId the ID of the group whose files will be exported
   * @param destination the destination file or directory for the exported files
   */
  public void exportGroupFiles(String username, String groupId, File destination) {
    exportGroupFiles.execute(new ExportGroupFilesInputData(username, groupId, destination));
  }
}
