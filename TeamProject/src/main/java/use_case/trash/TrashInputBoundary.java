package use_case.trash;

/**
 * Defines the input operations for the Trash use case.
 */
public interface TrashInputBoundary {
  /**
   * Moves a task to the trash.
   *
   * @param inputData the information identifying the task to move
   */
  void moveToTrash(TrashInputData inputData);

  /**
   * Restores a task from the trash.
   *
   * @param inputData the information identifying the task to restore
   */
  void restore(TrashInputData inputData);

  /**
   * Displays the trashed tasks belonging to a group.
   *
   * @param groupId the ID of the group whose trash contents will be displayed
   */
  void showTrash(String groupId);
}
