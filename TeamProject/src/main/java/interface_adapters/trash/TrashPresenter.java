package interface_adapters.trash;

import entity.Task;
import java.util.ArrayList;
import java.util.List;
import use_case.trash.TrashOutputBoundary;
import use_case.trash.TrashOutputData;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.creating_editing_task.TaskTableState;

public class TrashPresenter implements TrashOutputBoundary {
    private final TrashViewModel viewModel;
    private final TaskTableViewModel taskTableViewModel;

    public TrashPresenter(TrashViewModel viewModel, TaskTableViewModel taskTableViewModel) {
        this.viewModel = viewModel;
        this.taskTableViewModel= taskTableViewModel;
    }

    @Override
    public void presentTrash(TrashOutputData outputData) {
        viewModel.setState(
                toItems(outputData.getActiveTasks()),
                toItems(outputData.getTrashedTasks()),
                outputData.getMessage(),
                false);

        TaskTableState state = taskTableViewModel.getState();
        state.getTasks().clear();
        state.getTasks().addAll(outputData.getActiveTasks());

        taskTableViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setState(viewModel.getActiveItems(), viewModel.getTrashedItems(), errorMessage, true);
    }

    private List<TrashItem> toItems(List<Task> tasks) {
        List<TrashItem> items = new ArrayList<>();
        for (Task task : tasks) {
            items.add(new TrashItem(task.getTask_id(), task.getTask_name()));
        }
        return items;
    }
}
