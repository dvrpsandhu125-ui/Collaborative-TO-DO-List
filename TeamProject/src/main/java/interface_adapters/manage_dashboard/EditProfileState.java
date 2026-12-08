package interface_adapters.manage_dashboard;

/**
 * Represents the current state of the edit profile view.
 *
 * <p>Stores user profile information, validation errors, and draft changes.
 * Supports saving and restoring draft changes through the Memento design pattern.
 */
public class EditProfileState {

  private String userId = "";
  private String username = "";
  private String color = "";

  private String userIdError = "";
  private String usernameError = "";
  private String passwordError = "";
  private String colorError = "";

  private String draftName = "";
  private String draftColor = "";

  /**
   * Constructs a copy of an existing edit profile state.
   *
   * @param copy the edit profile state to copy
   */
  public EditProfileState(EditProfileState copy) {
    userId = copy.userId;
    username = copy.username;
    color = copy.color;

    userIdError = copy.userIdError;
    usernameError = copy.usernameError;
    colorError = copy.colorError;

    draftName = copy.draftName;
    draftColor = copy.draftColor;
  }

  /**
   * Constructs an edit profile state with default field values.
   */
  public EditProfileState() {
  }

  public void setUserId(String userId) {
    this.userId = userId;
  }

  public String getUserId() {
    return userId;
  }

  public void setName(String name) {
    this.username = name;
  }

  public String getName() {
    return username;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public String getColor() {
    return color;
  }

  public void setUserIdError(String userIdError) {
    this.userIdError = userIdError;
  }

  public String getUserIdError() {
    return userIdError;
  }

  public void setNameError(String nameError) {
    this.usernameError = nameError;
  }

  public String getNameError() {
    return usernameError;
  }

  public void setPasswordError(String passwordError) {
    this.passwordError = passwordError;
  }

  public String getPasswordError() {
    return passwordError;
  }

  public void setColorError(String colorError) {
    this.colorError = colorError;
  }

  public String getColorError() {
    return colorError;
  }

  /**
   * Creates a memento containing a snapshot of the current draft profile information.
   *
   * @return a memento representing the current draft profile information
   */
  public EditProfileMemento createMemento() {
    return new EditProfileMemento(this);
  }

  /**
   * Restores draft profile information from a previously saved memento.
   *
   * @param memento the memento containing the previous draft profile information
   */
  public void restoreMemento(EditProfileMemento memento) {
    this.draftName = memento.getUsername();
    this.draftColor = memento.getColor();
  }

  public void setDraftName(String draftName) {
    this.draftName = draftName;
  }

  public String getDraftName() {
    return draftName;
  }

  public void setDraftColor(String draftColor) {
    this.draftColor = draftColor;
  }

  public String getDraftColor() {
    return draftColor;
  }

}