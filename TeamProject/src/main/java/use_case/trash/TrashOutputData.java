package use_case.trash;

import entity.Task;
import java.util.List;

/**
 * Stores the output data produced by the Trash use case.
 */
public class TrashOutputData {
  private final List<Task> activeTasks;
  private final List<Task> trashedTasks;
  private final String message;

  /**
   * Creates output data containing the active and trashed tasks.
   *
   * @param activeTasks the tasks that have not been moved to the trash
   * @param trashedTasks the tasks that have been moved to the trash
   * @param message the message describing the result of the operation
   */
  public TrashOutputData(List<Task> activeTasks, List<Task> trashedTasks, String message) {
    this.activeTasks = activeTasks;
    this.trashedTasks = trashedTasks;
    this.message = message;
  }

  public List<Task> getActiveTasks() {
    return activeTasks;
  }

  public List<Task> getTrashedTasks() {
    return trashedTasks;
  }

  public String getMessage() {
    return message;
  }
}
