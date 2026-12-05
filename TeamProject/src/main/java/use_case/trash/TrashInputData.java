package use_case.trash;

public class TrashInputData {
    private final int taskId;
    private final String groupId;

    public TrashInputData(int taskId, String groupId) {
        this.taskId = taskId;
        this.groupId = groupId;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getGroupId() {
        return groupId;
    }
}
