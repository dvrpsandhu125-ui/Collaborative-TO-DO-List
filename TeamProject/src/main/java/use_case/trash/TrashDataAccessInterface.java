package use_case.trash;

import entity.Task;
import java.util.List;

/**
 * Defines data access operations for managing trashed tasks.
 */
public interface TrashDataAccessInterface {
  /**
   * Saves a task to the data store.
   *
   * @param task the task to save
   */
  void saveTask(Task task);

  /**
   * Retrieves a task by its ID.
   *
   * @param taskId the ID of the task to retrieve
   * @return the task with the specified ID, or null if no task is found
   */
  Task getTask(int taskId);

  /**
   * Retrieves all tasks belonging to a specified group.
   *
   * @param groupId the ID of the group
   * @return the list of tasks belonging to the group
   */
  List<Task> getTasksByGroup(String groupId);
}
