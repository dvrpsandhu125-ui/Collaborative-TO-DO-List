package use_case.create_editing_task.creating_task;

import entity.Task;
import use_case.create_editing_task.CreateTaskDataAccessInterface;

/**
 * Handles the creation of tasks by validating input,
 * saving tasks, and presenting the result.
 */
public class CreateTaskInteractor implements CreateTaskInputBoundary {
  private final CreateTaskDataAccessInterface createTaskDataAccessObject;
  private final CreateTaskOutputBoundary createTaskPresenter;

  /**
   * Creates a CreateTaskInteractor.
   *
   * @param createTaskDataAccessObject provides access to task data
   * @param createTaskPresenter presents the result of the create task use case
   */
  public CreateTaskInteractor(CreateTaskDataAccessInterface createTaskDataAccessObject,
                              CreateTaskOutputBoundary createTaskPresenter) {
    this.createTaskDataAccessObject = createTaskDataAccessObject;
    this.createTaskPresenter = createTaskPresenter;
  }

  @Override
  public void execute(CreateTaskInputData createTaskInputData) {
    if (createTaskInputData.getName() == null
            || createTaskInputData.getName().isBlank()) {
      createTaskPresenter.prepareFailView("Task name cannot be empty.");
    } else if (createTaskInputData.getDescription() == null
            || createTaskInputData.getDescription().isBlank()) {
      createTaskPresenter.prepareFailView("Task description cannot be empty.");
    } else if (createTaskInputData.getDescription().length() > 200) {
      createTaskPresenter.prepareFailView("The description cannot exceed 200 characters.");
    } else {
      int taskId = createTaskDataAccessObject.generateTaskId();
      final Task task = new Task(createTaskInputData.getGroupId(),
          taskId,
          createTaskInputData.getName(),
          createTaskInputData.getDescription(),
          createTaskInputData.getStatus(),
          createTaskInputData.getDeadline(),
          createTaskInputData.getLocation(),
          createTaskInputData.getAssignedMembers()
      );

      createTaskDataAccessObject.saveTask(task);

      CreateTaskOutputData outputData = new CreateTaskOutputData(
          task.getTask_id(),
          task.getGroupId(),
          task.getTask_name(),
          task.getTask_description(),
          task.getTask_status(),
          task.getLocation(),
          task.getDeadline(),
          task.getAssignedMembers()
      );

      createTaskPresenter.prepareSuccessView(outputData);
    }
  }
}
