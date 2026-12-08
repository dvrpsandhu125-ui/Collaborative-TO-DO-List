package interface_adapters.logged_in;

/**
 * The State information representing the logged-in user.
 */
public class LoggedInState {
  private String username = "";

  private String password = "";
  private String passwordError;

  /**
   * Constructs a copy of an existing logged-in state.
   *
   * @param copy the logged-in state to copy
   */
  public LoggedInState(LoggedInState copy) {
    username = copy.username;
    password = copy.password;
    passwordError = copy.passwordError;
  }

  /**
   * Constructs a logged-in state with default field values.
   */
  public LoggedInState() {

  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getPassword() {
    return password;
  }

  public void setPasswordError(String passwordError) {
    this.passwordError = passwordError;
  }

  public String getPasswordError() {
    return passwordError;
  }
}