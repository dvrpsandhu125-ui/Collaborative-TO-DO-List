package data_access;

import entity.Task;
import use_case.create_editing_task.CreateTaskDataAccessInterface;
import use_case.create_editing_task.EditTaskDataAccessInterface;
import use_case.manage_attachments.add_attachment.TaskLookupInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * In-memory implementation of the DAO for storing task data. This implementation does
 * NOT persist data between runs of the program.
 */
public class InMemoryTaskDataAccessObject implements
<<<<<<< HEAD
        CreateTaskDataAccessInterface,
        EditTaskDataAccessInterface,
        use_case.trash.TrashDataAccessInterface,
        TaskLookupInterface {
=======
    CreateTaskDataAccessInterface,
    EditTaskDataAccessInterface,
    use_case.trash.TrashDataAccessInterface {
>>>>>>> origin/main

  private final Map<Integer, Task> tasks = new HashMap<>();
  private int nextId = 1;

  @Override
  public void saveTask(Task task) {
    tasks.put(task.getTask_id(), task);
  }

  @Override
  public Task getTask(int task_id) {

    return tasks.get(task_id);
  }

  @Override
  public int generateTaskId() {
    return nextId++;
  }

  @Override
  public List<Task> getTasksByGroup(String groupId) {
    List<Task> result = new ArrayList<>();

    for (Task task : tasks.values()) {
      if (task.getGroupId().equals(groupId)) {
        result.add(task);
      }
    }

    return result;
  }

    @Override
    public String getGroupIdOfTask(int taskId) {
        Task task = tasks.get(taskId);
        return task == null ? null : task.getGroupId();
    }
}

