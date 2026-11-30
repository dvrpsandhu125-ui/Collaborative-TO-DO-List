package use_case.trash;

import entity.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTrashDataAccess implements TrashDataAccessInterface {
    private final Map<Integer, Task> tasks = new HashMap<>();

    @Override
    public void saveTask(Task task) {
        tasks.put(task.getTask_id(), task);
    }

    @Override
    public Task getTask(int task_id) {
        return tasks.get(task_id);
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
}
