package use_case.trash;

import entity.Task;
import java.util.List;

public interface TrashDataAccessInterface {
    void saveTask (Task task);

    Task getTask(int task_id);

    List<Task> getTasksByGroup(String groupId);
}
