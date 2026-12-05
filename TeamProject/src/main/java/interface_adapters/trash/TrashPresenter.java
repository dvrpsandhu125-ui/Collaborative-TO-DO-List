package interface_adapters.trash;

import entity.Task;
import java.util.ArrayList;
import java.util.List;
import use_case.trash.TrashOutputBoundary;
import use_case.trash.TrashOutputData;

public class TrashPresenter implements TrashOutputBoundary {
    private final TrashViewModel viewModel;

    public TrashPresenter(TrashViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void presentTrash(TrashOutputData outputData) {
        viewModel.setState(
                toItems(outputData.getActiveTasks()),
                toItems(outputData.getTrashedTasks()),
                outputData.getMessage(),
                false);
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
