package use_case.trash;

import entity.Task;
import java.util.ArrayList;
import java.util.List;

public class TrashUseCase {
    private final TrashDataAccessInterface dataAccess;

    public TrashUseCase(TrashDataAccessInterface dataAccess) {
        this.dataAccess = dataAccess;
    }

    public void moveToTrash(int taskId) {
        Task task = dataAccess.getTask(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task not found: " + taskId);
        }
        task.setDeleted(true);
        dataAccess.saveTask(task);
    }

    public void restore(int taskId) {
        Task task = dataAccess.getTask(taskId);
        if (task == null){
            throw new IllegalArgumentException("Task not found: " + taskId);
        }
        task.setDeleted(false);
        dataAccess.saveTask(task);
    }

    public List<Task> getActiveTasks(String groupId) {
        List<Task> active = new ArrayList<>();
        for (Task task : dataAccess.getTasksByGroup(groupId)) {
            if (!task.isDeleted()) {
                active.add(task);
            }
        }
        return active;
    }

    public List<Task> getTrashedTasks(String groupId) {
        List<Task> trashed = new ArrayList<>();
        for (Task task : dataAccess.getTasksByGroup(groupId)) {
            if (task.isDeleted()) {
                trashed.add(task);
            }
        }
        return trashed;
    }
}
