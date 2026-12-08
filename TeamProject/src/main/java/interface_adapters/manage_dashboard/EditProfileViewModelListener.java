package interface_adapters.manage_dashboard;

/**
 * Listens for changes and update notifications from the Edit Profile View Model.
 */
public interface EditProfileViewModelListener {

  /**
   * The edit profile state was updated.
   */
  void stateChanged();

  /**
   * A username change attempt occurred.
   */
  void usernameChanged();

  /**
   * A password change attempt occurred.
   */
  void passwordChanged();

  /**
   * A color change attempt occurred.
   */
  void colorChanged();

  /**
   * Notifies the view that the edit profile state has been restored through undo.
   */
  void undoStateChanged();

}
