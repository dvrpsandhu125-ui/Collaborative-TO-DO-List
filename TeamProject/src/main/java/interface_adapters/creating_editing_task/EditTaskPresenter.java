package interface_adapters.creating_editing_task;

import entity.Task;
import use_case.create_editing_task.editing_task.EditTaskOutputData;
import use_case.create_editing_task.editing_task.EditTaskOutputBoundary;


public class EditTaskPresenter implements EditTaskOutputBoundary {

    private final TaskTableViewModel taskViewModel;
    private final EditTaskViewModel editTaskViewModel;
    private Runnable onSuccess = () -> {};


    public EditTaskPresenter( TaskTableViewModel taskViewModel,  EditTaskViewModel editTaskViewModel) {
        this.taskViewModel = taskViewModel;
        this.editTaskViewModel = editTaskViewModel;
    }

    public void setOnSuccess(Runnable onSuccess) {
        this.onSuccess = onSuccess;
    }

    @Override
    public void prepareSuccessView(EditTaskOutputData response){
        // We need to update the task table view, which should shows the edited task.
        // We need to update/clear edit task view model that state is changed.
        final TaskTableState taskTableState = taskViewModel.getState();
        Task newTask = new Task(
                response.getGroup_id(),
                response.getTask_id(),
                response.getTask_name(),
                response.getTask_description(),
                response.getTask_status(),
                response.getDeadline(),
                response.getLocation(),
                response.getAssignedMembers());
        for (Task oldTask : taskTableState.getTasks()) {
            if (oldTask.getTask_id() == response.getTask_id()) {
                newTask.setScheduledDateTime(oldTask.getScheduledDateTime());
                break;
            }
        }

        taskTableState.updateTask(newTask);
        taskViewModel.notifyStateChanged();

        editTaskViewModel.clearHistory();
        editTaskViewModel.setState(new EditTaskState());
        editTaskViewModel.notifyStateChanged();

    }

    @Override
    public void prepareFailView( String error){
        final EditTaskState editTaskState = editTaskViewModel.getState();
        editTaskState.setError(error);
        editTaskViewModel.notifyStateChanged();
        onSuccess.run();
    }
}
