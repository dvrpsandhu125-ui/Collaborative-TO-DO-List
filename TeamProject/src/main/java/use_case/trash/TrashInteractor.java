package use_case.trash;

import entity.Task;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements the Trash use case for moving, restoring, and displaying tasks.
 */
public class TrashInteractor implements TrashInputBoundary {
  private final TrashDataAccessInterface dataAccess;
  private final TrashOutputBoundary presenter;

  /**
   * Creates a TrashInteractor.
   *
   * @param dataAccess provides access to task data
   * @param presenter presents the results of trash operations
   */
  public TrashInteractor(TrashDataAccessInterface dataAccess, TrashOutputBoundary presenter) {
    this.dataAccess = dataAccess;
    this.presenter = presenter;
  }

  @Override
  public void moveToTrash(TrashInputData inputData) {
    Task task = dataAccess.getTask(inputData.getTaskId());
    if (task == null || !task.getGroupId().equals(inputData.getGroupId())) {
      presenter.prepareFailView("Task not found in this group.");
      return;
    }
    task.delete();
    dataAccess.saveTask(task);
    presentTrash(inputData.getGroupId(), "Task moved to trash.");
  }

  @Override
  public void restore(TrashInputData inputData) {
    Task task = dataAccess.getTask(inputData.getTaskId());
    if (task == null || !task.getGroupId().equals(inputData.getGroupId())) {
      presenter.prepareFailView("Task not found in this group.");
      return;
    }
    task.restore();
    dataAccess.saveTask(task);
    presentTrash(inputData.getGroupId(), "Task restored.");
  }

  @Override
  public void showTrash(String groupId) {
    presentTrash(groupId, "");
  }

  private void presentTrash(String groupId, String message) {
    List<Task> active = new ArrayList<>();
    List<Task> trashed = new ArrayList<>();
    for (Task task : dataAccess.getTasksByGroup(groupId)) {
      if (task.isDeleted()) {
        trashed.add(task);
      } else {
        active.add(task);
      }
    }
    presenter.presentTrash(new TrashOutputData(active, trashed, message));
  }
}
