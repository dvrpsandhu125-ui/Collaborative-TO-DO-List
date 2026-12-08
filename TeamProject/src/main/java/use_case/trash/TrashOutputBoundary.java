package use_case.trash;

/**
 * Defines the output operations for the Trash use case.
 */
public interface TrashOutputBoundary {
  /**
   * Presents the active and trashed tasks to the view.
   *
   * @param outputData the task lists and message to display
   */
  void presentTrash(TrashOutputData outputData);

  /**
   * Prepares the view when a trash operation fails.
   *
   * @param errorMessage the reason the operation failed
   */
  void prepareFailView(String errorMessage);
}
