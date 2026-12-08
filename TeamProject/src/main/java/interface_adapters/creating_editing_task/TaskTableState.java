package interface_adapters.creating_editing_task;

import entity.Task;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the current state of the task table view.
 *
 * <p>Stores the selected group, its available members, and the tasks
 * displayed in the task table.
 */
public class TaskTableState {
  private String groupId;
  private List<Task> tasks = new ArrayList<>();
  private List<String> availableMembers = new ArrayList<>();

  public String getGroupId() {
    return groupId;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
  }

  public List<Task> getTasks() {
    return tasks;
  }

  /**
   * Replaces an existing task with the updated task matching its identifier.
   *
   * @param task the updated task
   */
  public void updateTask(Task task) {
    for (int i = 0; i < tasks.size(); i++) {
      if (tasks.get(i).getTaskId() == task.getTaskId()) {
        tasks.set(i, task);
        return;
      }
    }
  }

  /**
   * Adds a task to the task table state.
   *
   * @param task the task to add
   */
  public void addTask(Task task) {
    tasks.add(task);
  }

  public List<String> getAvailableMembers() {
    return availableMembers;
  }

  public void setAvailableMembers(List<String> availableMembers) {
    this.availableMembers = availableMembers;
  }
}