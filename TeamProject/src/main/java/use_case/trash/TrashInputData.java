package use_case.trash;

/**
 * Stores the input data required for the Trash use case.
 */
public class TrashInputData {
  private final int taskId;
  private final String groupId;

  /**
   * Creates input data for a trash operation.
   *
   * @param taskId the ID of the task involved in the operation
   * @param groupId the ID of the group containing the task
   */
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
