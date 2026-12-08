package use_case.create_editing_task.creating_task;

/**
 * Input boundary for the Create Task use case.
 */

public interface CreateTaskInputBoundary {

  /**
   * Creates a task using the supplied input data.
   *
   * @param inputData the information required to create the task
   */
  void execute(CreateTaskInputData inputData);
}
