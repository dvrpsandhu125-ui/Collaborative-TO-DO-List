package interface_adapters.creating_editing_task;

import interface_adapters.memento.MementoHistory;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the state of the edit task view.
 *
 * <p>Notifies registered listeners of state changes and supports undo
 * functionality through the Memento design pattern.
 */
public class EditTaskViewModel {

  private final List<EditTaskViewModelListener> listeners = new ArrayList<>();

  private static final String VIEW_MODEL_NAME = "edit task";

  private EditTaskState state = new EditTaskState();

  private final MementoHistory<EditTaskMemento> history = new MementoHistory<>();

  public EditTaskState getState() {
    return state;
  }

  public void setState(EditTaskState state) {
    this.state = state;
  }

  /**
   * Registers a listener to receive state change notifications.
   *
   * @param listener the listener to register
   */
  public void addListener(EditTaskViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the edit task state has changed.
   */
  public void notifyStateChanged() {
    for (EditTaskViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }

  /**
   * Saves a snapshot of the current edit task state to the memento history.
   */
  public void saveHistory() {
    history.save(getState().createMemento());
  }

  /**
   * Restores the previous edit task state if an undo operation is available.
   *
   * <p>Notifies registered listeners after restoring the state.
   */
  public void undo() {
    if (history.canUndo()) {
      EditTaskMemento memento = history.undo();
      getState().restoreMemento(memento);
      notifyStateChanged();
    }
  }

  /**
   * Clears the saved memento history.
   */
  public void clearHistory() {
    history.clear();
  }
}