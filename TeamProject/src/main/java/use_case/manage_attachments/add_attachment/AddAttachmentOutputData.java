package use_case.manage_attachments.add_attachment;

/**
 * Stores the output data produced by the Add Attachment use case.
 */
public class AddAttachmentOutputData {
  private final int taskId;
  private final String fileName;
  private final String url;

  /**
   * Creates output data for a successfully added attachment.
   *
   * @param taskId the ID of the task receiving the attachment
   * @param fileName the name of the attached file
   * @param url the URL where the file is stored
   */
  public AddAttachmentOutputData(int taskId, String fileName, String url) {
    this.taskId = taskId;
    this.fileName = fileName;
    this.url = url;
  }

  public int getTaskId() {
    return taskId;
  }

  public String getFileName() {
    return fileName;
  }

  public String getUrl() {
    return url;
  }
}

