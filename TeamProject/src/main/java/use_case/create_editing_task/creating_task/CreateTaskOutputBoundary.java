package use_case.create_editing_task.creating_task;

public interface CreateTaskOutputBoundary {

  /**
   * Prepares the view after a task has been successfully created.
   *
   * @param response the output data containing the created task's details
   */
  void prepareSuccessView(CreateTaskOutputData response);
  /**
   * Prepares the view when task creation fails.
   *
   * @param response the reason task creation failed
   */
  void prepareFailView(String response);
}
