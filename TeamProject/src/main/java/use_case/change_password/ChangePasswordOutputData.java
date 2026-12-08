package use_case.change_password;

/**
 * Output Data for the Change Password Use Case.
 */
public class ChangePasswordOutputData {

  private final String username;

  /**
   * Creates output data for a successful password change.
   *
   * @param username the username of the user whose password was changed
   */

  public ChangePasswordOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }
}
