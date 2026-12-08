package interface_adapters.manage_dashboard;

import interface_adapters.memento.MementoHistory;
import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Edit Profile view.
 * Stores profile state, manages undo history, and notifies listeners of state changes.
 */
public class EditProfileViewModel {

  private final List<EditProfileViewModelListener> listeners = new ArrayList<>();
  public static final String VIEW_NAME = "editing profile";
  private EditProfileState state = new EditProfileState();
  private final MementoHistory<EditProfileMemento> history = new MementoHistory<>();

  public EditProfileState getState() {
    return this.state;
  }

  public void setState(EditProfileState state) {
    this.state = state;
  }

  /**
   * Adds a listener to be notified of edit profile state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(EditProfileViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all listeners that the edit profile state has changed.
   */
  public void notifyStateChanged() {
    for (EditProfileViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }

  /**
   * Notifies all listeners that the username has changed.
   */
  public void notifyUsernameChangeUpdate() {
    for (EditProfileViewModelListener listener : listeners) {
      listener.usernameChanged();
    }
  }

  /**
   * Notifies all listeners that the password has changed.
   */
  public void notifyPasswordChangeUpdate() {
    for (EditProfileViewModelListener listener : listeners) {
      listener.passwordChanged();
    }
  }

  /**
   * Notifies all listeners that the color has changed.
   */
  public void notifyColorChangeUpdate() {
    for (EditProfileViewModelListener listener : listeners) {
      listener.colorChanged();
    }
  }

  /**
   * Saves the current draft profile state to the undo history.
   */
  public void saveHistory() {
    history.save(state.createMemento());
  }

  /**
   * Restores the previous draft profile state if an undo operation is available.
   */
  public void undo() {
    if (history.canUndo()) {
      EditProfileMemento memento = history.undo();

      state.restoreMemento(memento);
      notifyUndoStateChanged();
    }
  }

  /**
   * Clears all saved profile state from the undo history.
   */
  public void clearHistory() {
    history.clear();
  }

  /**
   * Notifies all listeners that the draft profile state has been restored.
   */
  public void notifyUndoStateChanged() {
    for (EditProfileViewModelListener listener : listeners) {
      listener.undoStateChanged();
    }
  }
}
