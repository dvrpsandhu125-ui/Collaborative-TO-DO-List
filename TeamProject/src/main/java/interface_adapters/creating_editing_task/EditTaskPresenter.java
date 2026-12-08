package interface_adapters.creating_editing_task;

import entity.Task;
import use_case.create_editing_task.editing_task.EditTaskOutputBoundary;
import use_case.create_editing_task.editing_task.EditTaskOutputData;

/**
 * Presents the results of the edit task use case.
 *
 * <p>Updates the task table and resets the edit task state upon successful
 * task modification, or displays an error message if the operation fails.
 */
public class EditTaskPresenter implements EditTaskOutputBoundary {

  private final TaskTableViewModel taskViewModel;
  private final EditTaskViewModel editTaskViewModel;
  private Runnable onSuccess = () -> {
  };

  /**
   * Constructs a presenter for the edit task use case.
   *
   * @param taskViewModel the view model for the task table
   * @param editTaskViewModel the view model for editing tasks
   */
  public EditTaskPresenter(TaskTableViewModel taskViewModel, EditTaskViewModel editTaskViewModel) {
    this.taskViewModel = taskViewModel;
    this.editTaskViewModel = editTaskViewModel;
  }

  public void setOnSuccess(Runnable onSuccess) {
    this.onSuccess = onSuccess;
  }

  @Override
  public void prepareSuccessView(EditTaskOutputData response) {
    // We need to update the task table view, which should shows the edited task.
    // We need to update/clear edit task view model that state is changed.
    final TaskTableState taskTableState = taskViewModel.getState();
    Task newTask = new Task(
        response.getGroupId(),
        response.getTaskId(),
        response.getTaskName(),
        response.getTaskDescription(),
        response.getTaskStatus(),
        response.getDeadline(),
        response.getLocation(),
        response.getAssignedMembers());
    for (Task oldTask : taskTableState.getTasks()) {
      if (oldTask.getTaskId() == response.getTaskId()) {
        newTask.setScheduledDateTime(oldTask.getScheduledDateTime());
        break;
      }
    }

    taskTableState.updateTask(newTask);
    taskViewModel.notifyStateChanged();

    editTaskViewModel.clearHistory();
    editTaskViewModel.setState(new EditTaskState());
    editTaskViewModel.notifyStateChanged();
    onSuccess.run();

  }

  @Override
  public void prepareFailView(String error) {
    final EditTaskState editTaskState = editTaskViewModel.getState();
    editTaskState.setError(error);
    editTaskViewModel.notifyStateChanged();
  }
}