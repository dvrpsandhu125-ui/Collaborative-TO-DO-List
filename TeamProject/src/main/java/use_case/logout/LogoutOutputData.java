package use_case.logout;

/**
 * Output Data for the Logout Use Case.
 */
public class LogoutOutputData {

  private final String username;

  /**
   * Creates output data for a successful logout.
   *
   * @param username the username of the user who logged out
   */

  public LogoutOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}