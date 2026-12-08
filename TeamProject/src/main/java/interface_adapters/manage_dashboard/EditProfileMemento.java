package interface_adapters.manage_dashboard;

/**
 * Stores a snapshot of the draft edit profile state.
 *
 * <p>Supports the Memento design pattern by preserving the draft username
 * and color for undo operations.
 */
public class EditProfileMemento {
  private final String username;
  private final String color;

  /**
   * Constructs a memento containing a snapshot of the current draft profile.
   *
   * @param state the edit profile state to preserve
   */

  public EditProfileMemento(EditProfileState state) {
    this.username = state.getDraftName();
    this.color = state.getDraftColor();
  }

  public String getUsername() {
    return username;
  }

  public String getColor() {
    return color;
  }

}