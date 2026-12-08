package use_case.create_editing_task.editing_task;

/**
 * Output boundary for the Edit Task use case.
 */
public interface EditTaskOutputBoundary {

  /**
   * Prepares the view after a task has been successfully updated.
   *
   * @param response the output data containing the updated task's details
   */

  void prepareSuccessView(EditTaskOutputData response);

  /**
   * Prepares the view when editing a task fails.
   *
   * @param response the reason the edit operation failed
   */

  void prepareFailView(String response);
}
