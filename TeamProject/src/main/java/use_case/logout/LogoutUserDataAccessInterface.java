package use_case.logout;

import entity.User;

/**
 * DAO interface for the Logout Use Case.
 */
public interface LogoutUserDataAccessInterface {

  /**
   * Returns the username of the current user of the application.
   *
   * @return the username of the current user
   */
  String getCurrentUserId();

  /**
   * Sets the user Id indicating who is the current user of the application.
   *
   * @param userId the current user
   */
  void setCurrentUserId(String userId);

  /**
   * Retrieves a user by their ID.
   *
   * @param userId the ID of the user to retrieve
   * @return the user with the specified ID
   */

  User get(String userId);
}
