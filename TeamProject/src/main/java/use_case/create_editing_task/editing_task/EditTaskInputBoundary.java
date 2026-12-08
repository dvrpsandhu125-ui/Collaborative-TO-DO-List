package use_case.create_editing_task.editing_task;

/**
 * Input boundary for the Edit Task use case.
 */

public interface EditTaskInputBoundary {

  /**
   * Updates a task using the supplied input data.
   *
   * @param editTaskInputData the information required to edit the task
   */
  void execute(EditTaskInputData editTaskInputData);
}
