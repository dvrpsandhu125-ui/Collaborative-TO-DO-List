package use_case.trash;

import entity.Task;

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
}
