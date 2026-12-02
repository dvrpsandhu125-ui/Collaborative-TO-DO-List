package interface_adapters.trash;

import use_case.trash.TrashInputBoundary;
import use_case.trash.TrashInputData;

public class TrashController {
    private final TrashInputBoundary interactor;

    public TrashController(TrashInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void moveToTrash (int taskId, String groupId) {
        interactor.moveToTrash(new TrashInputData(taskId, groupId));
    }

    public void restore (int taskId, String groupId) {
        interactor.restore(new TrashInputData(taskId, groupId));
    }

    public void showTrash (int taskId, String groupId) {
        interactor.showTrash(groupId);
    }
}
