package use_case.manage_dashboard.edit_password;

/**
 * The Input Data for the Edit Password Use Case.
 */

public class EditPasswordInputData {

  private final String userId;
  private final String password;

  /**
   * Creates input data for changing a user's password.
   *
   * @param userId the ID of the user whose password is being changed
   * @param password the new password
   */
  public EditPasswordInputData(String userId, String password) {
    this.userId = userId;
    this.password = password;
  }

  String getUserId() {
    return userId;
  }

  String getPassword() {
    return password;
  }

}
