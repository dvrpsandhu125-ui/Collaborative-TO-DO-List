package use_case.create_editing_task.editing_task;

import entity.Task;
import use_case.create_editing_task.EditTaskDataAccessInterface;

/**
 * Implements the Edit Task use case.
 */
public class EditTaskInteractor implements EditTaskInputBoundary {

  private final EditTaskDataAccessInterface editTaskDataAccessObject;
  private final EditTaskOutputBoundary editTaskPresenter;

  /**
   * Creates an EditTaskInteractor.
   *
   * @param editTaskDataAccessObject provides access to task data
   * @param editTaskPresenter presents the result of the edit task use case
   */
  public EditTaskInteractor(EditTaskDataAccessInterface editTaskDataAccessObject,
                            EditTaskOutputBoundary editTaskPresenter) {
    this.editTaskDataAccessObject = editTaskDataAccessObject;
    this.editTaskPresenter = editTaskPresenter;
  }

  /**
   * Validates the task information and updates the existing task.
   *
   * @param editTaskInputData the information required to edit the task
   */

  public void execute(EditTaskInputData editTaskInputData) {

    if (editTaskInputData.getName() == null
            || editTaskInputData.getName().isBlank()) {
      editTaskPresenter.prepareFailView("Task name cannot be empty.");
    } else if (editTaskInputData.getDescription() == null
            || editTaskInputData.getDescription().isBlank()) {
      editTaskPresenter.prepareFailView("Task description cannot be empty.");
    } else if (editTaskInputData.getDescription().length() > 200) {
      editTaskPresenter.prepareFailView("The description cannot exceed 200 characters.");
    } else {
      Task existingTask = editTaskDataAccessObject.getTask(editTaskInputData.getTaskId());
      final Task task = new Task(editTaskInputData.getGroupId(),
          editTaskInputData.getTaskId(),
          editTaskInputData.getName(),
          editTaskInputData.getDescription(),
          editTaskInputData.getStatus(),
          editTaskInputData.getDeadline(),
          editTaskInputData.getLocation(),
          editTaskInputData.getAssignedMembers()
      );

      if (existingTask != null) {
        task.setScheduledDateTime(existingTask.getScheduledDateTime());
      }

      editTaskDataAccessObject.saveTask(task);

      EditTaskOutputData outputData = new EditTaskOutputData(
          task.getTask_id(),
          task.getGroupId(),
          task.getTask_name(),
          task.getTask_description(),
          task.getTask_status(),
          task.getLocation(),
          task.getDeadline(),
          task.getAssignedMembers()
      );

      editTaskPresenter.prepareSuccessView(outputData);
    }
  }
}

