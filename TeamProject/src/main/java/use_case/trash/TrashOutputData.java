package use_case.trash;

import entity.Task;
import java.util.List;

public class TrashOutputData {
    private final List<Task> activeTasks;
    private final List<Task> trashedTasks;
    private final String message;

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
