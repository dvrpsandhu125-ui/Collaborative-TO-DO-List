package use_case.change_password;

import entity.User;

/**
 * The DAO interface for the Change Password Use Case.
 */
public interface ChangePasswordUserDataAccessInterface {

  /**
   * Retrieves a user by username.
   *
   * @param username the username of the user
   * @return the user associated with the username
   */

  User get(String username);
  /**
   * Updates the user's password in the data store.
   *
   * @param user the user whose password is to be updated
   */

  void changePassword(User user);
}