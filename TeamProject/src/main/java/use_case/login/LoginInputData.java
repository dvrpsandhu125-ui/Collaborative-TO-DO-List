package use_case.login;

/**
 * The Input Data for the Login Use Case.
 */
public class LoginInputData {

  private final String username;
  private final String password;

  /**
   * Creates input data for logging in.
   *
   * @param username the username of the user
   * @param password the user's password
   */

  public LoginInputData(String username, String password) {
    this.username = username;
    this.password = password;
  }

  String getUsername() {
    return username;
  }

  String getPassword() {
    return password;
  }

}