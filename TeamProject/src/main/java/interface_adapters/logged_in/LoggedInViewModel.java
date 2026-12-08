package interface_adapters.logged_in;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Logged In View.
 */
public class LoggedInViewModel {

  private final List<LoggedInViewModelListener> listeners = new ArrayList<>();

  public static final String VIEW_NAME = "logged in";

  private LoggedInState state = new LoggedInState();

  public LoggedInState getState() {
    return this.state;
  }

  public void setState(LoggedInState state) {
    this.state = state;
  }

  /**
   * Registers a listener to receive state change notifications.
   *
   * @param listener the listener to register
   */
  public void addListener(LoggedInViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the logged-in state has changed.
   */
  public void notifyStateChanged() {
    for (LoggedInViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }

  /**
   * Notifies all registered listeners of a password change update.
   */
  public void notifyPasswordChangeUpdate() {
    for (LoggedInViewModelListener listener : listeners) {
      listener.passwordChanged();
    }
  }
}