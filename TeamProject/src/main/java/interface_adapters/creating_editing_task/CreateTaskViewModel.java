package interface_adapters.creating_editing_task;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the state of the create task view.
 *
 * <p>Notifies registered listeners when the create task state changes.
 */
public class CreateTaskViewModel {
  private final List<CreateTaskViewModelListener> listeners = new ArrayList<>();

  private static final String VIEW_MODEL_NAME = "create task";

  private CreateTaskState state = new CreateTaskState();

  public CreateTaskState getState() {
    return state;
  }

  public void setState(CreateTaskState state) {
    this.state = state;
  }

  /**
   * Registers a listener to receive state change notifications.
   *
   * @param listener the listener to register
   */
  public void addListener(CreateTaskViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the create task state has changed.
   */
  public void notifyStateChanged() {
    for (CreateTaskViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}