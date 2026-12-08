package interface_adapters.creating_editing_task;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the state of the task table view.
 *
 * <p>Notifies registered listeners when the task table state changes.
 */
public class TaskTableViewModel {

  private final List<TaskTableViewModelListener> listeners = new ArrayList<>();

  public static final String VIEW_MODEL_NAME = " task table";

  private TaskTableState state = new TaskTableState();

  public TaskTableState getState() {
    return state;
  }

  public void setState(TaskTableState state) {
    this.state = state;
  }

  /**
   * Registers a listener to receive state change notifications.
   *
   * @param listener the listener to register
   */
  public void addListener(TaskTableViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the task table state has changed.
   */
  public void notifyStateChanged() {
    for (TaskTableViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }

}