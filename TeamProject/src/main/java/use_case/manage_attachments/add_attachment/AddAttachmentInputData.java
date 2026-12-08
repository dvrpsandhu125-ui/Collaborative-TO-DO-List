package use_case.manage_attachments.add_attachment;

import java.io.File;

/**
 * Stores the input data required for the Add Attachment use case.
 */
public class AddAttachmentInputData {
  private final String requesterUsername;
  private final int taskId;
  private final File file;

  /**
   * Creates input data for adding an attachment to a task.
   *
   * @param requesterUsername the username of the user adding the attachment
   * @param taskId the ID of the task receiving the attachment
   * @param file the file to attach to the task
   */

  public AddAttachmentInputData(String requesterUsername, int taskId, File file) {
    this.requesterUsername = requesterUsername;
    this.taskId = taskId;
    this.file = file;
  }

  /**
   * Returns the username of the user requesting the attachment.
   *
   * @return the requester's username
   */

  public String getRequesterUsername() {
    return requesterUsername;
  }

  public int getTaskId() {
    return taskId;
  }

  public File getFile() {
    return file;
  }
}

