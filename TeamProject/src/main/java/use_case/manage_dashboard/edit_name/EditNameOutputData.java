package use_case.manage_dashboard.edit_name;

/**
 * Output Data for the Edit Name Use Case.
 */

public class EditNameOutputData {

  private final String username;

  /**
   * Creates output data for a successfully updated username.
   *
   * @param username the updated username
   */

  public EditNameOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }

}
