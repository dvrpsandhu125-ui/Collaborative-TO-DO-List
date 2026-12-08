package use_case.login;

/**
 * Output Data for the Login Use Case.
 */
public class LoginOutputData {

  private final String userId;
  private final String username;

  /**
   * Creates output data for a successful login.
   *
   * @param userId the identifier of the logged-in user
   * @param username the username of the logged-in user
   */

  public LoginOutputData(String userId, String username) {
    this.userId = userId;
    this.username = username;
  }

  public String getUserId() {
    return userId;
  }

  public String getUsername() {
    return username;
  }

}