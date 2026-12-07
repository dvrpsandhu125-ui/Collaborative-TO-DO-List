package use_case.manage_attachments.add_attachment;

public interface TaskLookupInterface {
  /**
   * @return the id of the group the task belongs to, or null if the task does not exist.
   */
  String getGroupIdOfTask(int taskId);
}

