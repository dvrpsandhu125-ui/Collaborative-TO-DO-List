package use_case.manage_dashboard.edit_password;

import entity.User;

/**
 * Defines data access operations for the Edit Password use case.
 */
public interface EditPasswordUserDataAccessInterface {
  /**
   * Returns the user with the given username, or null if none exists.
   *
   * @param username the username to look up
   * @return the matching user, or null
   */
  User get(String username);

  /**
   * Updates the system to record this user's password.
   *
   * @param user the user whose password is to be updated/edited.
   */
  void updatePassword(User user);

}
