package interface_adapters.creating_editing_task;

import entity.Task;
import use_case.create_editing_task.creating_task.CreateTaskOutputBoundary;
import use_case.create_editing_task.creating_task.CreateTaskOutputData;

/**
 * Presents the results of the creating task use case.
 *
 * <p>Updates the task table and resets the creating task state upon successful
 * task creation, or displays an error message if the operation fails.
 */
public class CreateTaskPresenter implements CreateTaskOutputBoundary {

  private final TaskTableViewModel taskViewModel;
  private final CreateTaskViewModel createTaskViewModel;
  private final Task task;
  private Runnable onSuccess = () -> {
  };

  /**
   * Constructs a presenter for the creating task use case.
   *
   * @param taskViewModel the view model for the task table
   * @param createTaskViewModel the view model for creating tasks
   * @param task the task entity provided to the presenter
   */
  public CreateTaskPresenter(TaskTableViewModel taskViewModel,
                             CreateTaskViewModel createTaskViewModel, Task task) {
    this.taskViewModel = taskViewModel;
    this.createTaskViewModel = createTaskViewModel;
    this.task = task;
  }

  public void setOnSuccess(Runnable onSuccess) {
    this.onSuccess = onSuccess;
  }

  @Override
  public void prepareSuccessView(CreateTaskOutputData response) {
    // We need to update the task table view, which should shows the created task.
    // We need to update/clear create task view model that state is changed.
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

    taskTableState.addTask(newTask);
    taskViewModel.notifyStateChanged();

    createTaskViewModel.setState(new CreateTaskState());
    createTaskViewModel.notifyStateChanged();
    onSuccess.run();

  }

  @Override
  public void prepareFailView(String error) {
    final CreateTaskState createTaskState = createTaskViewModel.getState();
    createTaskState.setError(error);
    createTaskViewModel.notifyStateChanged();
  }
}