package data_access;

import entity.Task;
import use_case.create_editing_task.CreateTaskDataAccessInterface;
import use_case.manage_attachments.add_attachment.TaskLookupInterface;

/**
 * Looks up the group associated with a task.
 */
public class AttachmentTaskLookupAdapter implements TaskLookupInterface {

  private final CreateTaskDataAccessInterface taskDataAccessObject;

  /**
   * Constructs an adapter for retrieving task information.
   *
   * @param taskDataAccessObject the data access interface used to retrieve tasks
   */
  public AttachmentTaskLookupAdapter(
      CreateTaskDataAccessInterface taskDataAccessObject) {
    this.taskDataAccessObject = taskDataAccessObject;
  }

  @Override
  public String getGroupIdOfTask(int taskId) {
    Task task = taskDataAccessObject.getTask(taskId);

    if (task == null) {
      return null;
    }

    return task.getGroupId();
  }
}