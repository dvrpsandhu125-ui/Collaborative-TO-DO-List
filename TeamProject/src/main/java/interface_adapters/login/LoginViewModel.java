package interface_adapters.login;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Login View.
 */
public class LoginViewModel {

  private final List<LoginViewModelListener> listeners = new ArrayList<>();

  public static final String VIEW_NAME = "Log In";

  private LoginState state = new LoginState();

  /**
   * Returns the current login state.
   *
   * @return the current login state
   */

  public LoginState getState() {
    return this.state;
  }

  public void setState(LoginState state) {
    this.state = state;
  }

  /**
   * Adds a listener to be notified when the login state changes.
   *
   * @param listener the listener to add
   */

  public void addListener(LoginViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the login state has changed.
   */
  public void notifyStateChanged() {
    for (LoginViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }

}