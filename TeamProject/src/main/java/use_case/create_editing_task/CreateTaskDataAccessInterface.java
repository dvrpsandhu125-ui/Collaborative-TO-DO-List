package use_case.create_editing_task;

import entity.Task;

/**
 * Data access interface for creating and retrieving tasks.
 */
public interface CreateTaskDataAccessInterface {

  /**
   * Saves a task to the data store.
   *
   * @param task the task to save
   */
  void saveTask(Task task);
  /**
   * Retrieves a task by its ID.
   *
   * @param taskId the identifier of the task
   * @return the task with the specified ID, or null if no task is found
   */

  Task getTask(int taskId);
  /**
   * Generates a unique task ID.
   *
   * @return the generated task ID
   */

  int generateTaskId();
}
