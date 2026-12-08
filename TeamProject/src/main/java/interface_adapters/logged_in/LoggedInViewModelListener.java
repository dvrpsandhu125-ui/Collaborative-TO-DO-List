package interface_adapters.logged_in;

/**
 * Defines the listener interface for logged-in view model state changes.
 */
public interface LoggedInViewModelListener {

  /**
   * The logged-in state was updated.
   */
  void stateChanged();

  /**
   * A password change attempt occurred.
   */
  void passwordChanged();
}