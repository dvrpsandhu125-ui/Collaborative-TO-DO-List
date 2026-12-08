package use_case.logout;

/**
 * Stores the input data required for the Logout use case.
 */
public class LogoutInputData {
  private final String username;

  /**
   * Creates the input data for logging out.
   *
   * @param username the username of the user logging out
   */

  public LogoutInputData(String username) {
    this.username = username;
  }

  /**
   * Returns the username of the user logging out.
   *
   * @return the username
   */

  public String getUsername() {
    return username;
  }
}

