package use_case.manage_attachments.add_attachment;

/**
 * Provides methods for looking up task information.
 */
public interface TaskLookupInterface {
  /**
   * Retrieves the ID of the group associated with a task.
   *
   * @param taskId the ID of the task to look up
   * @return the ID of the group the task belongs to, or null if the task does not exist
   */
  String getGroupIdOfTask(int taskId);
}

