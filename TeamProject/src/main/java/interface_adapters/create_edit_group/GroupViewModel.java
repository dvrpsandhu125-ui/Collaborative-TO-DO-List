package interface_adapters.create_edit_group;

import interface_adapters.memento.MementoHistory;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the state and listeners of the group management view.
 *
 * <p>Supports undo operations through the Memento design pattern
 * and notifies registered listeners when the state changes.
 */
public class GroupViewModel {
  private GroupState state = new GroupState();
  private final List<GroupViewModelListener> listeners = new ArrayList<>();
  private final MementoHistory<GroupMemento> history = new MementoHistory<>();

  public GroupState getState() {
    return state;
  }

  public void setState(GroupState state) {
    this.state = state;
  }   // does not notify

  /**
   * Registers a listener to receive state change notifications.
   *
   * @param l the listener to register
   */
  public void addListener(GroupViewModelListener l) {
    listeners.add(l);
  }

  /**
   * Presenters call this after updating the state.
   */
  public void fireStateChanged() {
    for (GroupViewModelListener l : listeners) {
      l.stateChanged();
    }
  }

  /**
   * Saves a snapshot of the current draft group names for undo operations.
   */
  public void saveState() {
    history.save(getState().createMemento());
  }

  /**
   * Restores the previously saved state if available and notifies listeners.
   */
  public void undo() {
    if (history.canUndo()) {
      getState().restoreMemento(history.undo());
      fireStateChanged();
    }
  }

  /**
   * Clears the saved memento history.
   */
  public void clearHistory() {
    history.clear();
  }
}