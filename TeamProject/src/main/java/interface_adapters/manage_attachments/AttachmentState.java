package interface_adapters.manage_attachments;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores the state of the attachment view.
 */
public class AttachmentState {

  /**
   * One row in the attachment list (plain strings, no entities).
   */
  public static class Row {
    private final String fileName;
    private final String url;

    /**
     * Creates an attachment row.
     *
     * @param fileName the name of the attached file
     * @param url the URL of the attached file
     */
    public Row(String fileName, String url) {
      this.fileName = fileName;
      this.url = url;
    }

    public String getFileName() {
      return fileName;
    }

    public String getUrl() {
      return url;
    }

    @Override
    public String toString() {
      return fileName;
    }
  }

  private String username = "";
  private String groupId = "";
  private int taskId;
  private final List<Row> rows = new ArrayList<>();
  private String message = "";
  private boolean error;

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getGroupId() {
    return groupId;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
  }

  public int getTaskId() {
    return taskId;
  }

  public void setTaskId(int taskId) {
    this.taskId = taskId;
  }

  public List<Row> getRows() {
    return rows;
  }

  public String getMessage() {
    return message;
  }

  public boolean isError() {
    return error;
  }

  /**
   * Sets the message and indicates whether it represents an error.
   *
   * @param message the message to display
   * @param error true if the message represents an error; false otherwise
   */
  public void setMessage(String message, boolean error) {
    this.message = message == null ? "" : message;
    this.error = error;
  }
}

