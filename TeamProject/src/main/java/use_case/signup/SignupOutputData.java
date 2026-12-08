package use_case.signup;

/**
 * Output Data for the Signup Use Case.
 */
public class SignupOutputData {
  private final String username;

  /**
   * Creates output data for a successfully registered user.
   *
   * @param username the username of the newly registered user
   */
  public SignupOutputData(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }

}