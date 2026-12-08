package use_case.change_password;

/**
 * The input data for the Change Password Use Case.
 */
public class ChangePasswordInputData {

  private final String password;
  private final String username;

  /**
   * Creates input data for changing a user's password.
   *
   * @param password the new password
   * @param username the username of the user
   */

  public ChangePasswordInputData(String password, String username) {
    this.password = password;
    this.username = username;
  }

  String getPassword() {
    return password;
  }

  String getUsername() {
    return username;
  }

}
