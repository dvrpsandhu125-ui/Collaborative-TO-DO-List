package use_case.manage_dashboard.edit_password;

/**
 * Output Data for the Edit Password Use Case.
 */

public class EditPasswordOutputData {
  private final String password;

  /**
   * Creates output data for a successfully updated password.
   *
   * @param password the updated password
   */
  public EditPasswordOutputData(String password) {
    this.password = password;
  }

  public String getPassword() {
    return password;
  }

}
