package interface_adapters.creating_editing_task;

import entity.Task;
import entity.User;

import java.util.ArrayList;
import java.util.List;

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

    public void updateTask(Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getTask_id() == task.getTask_id()) {
                tasks.set(i, task);
                return;
            }
        }
    }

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
