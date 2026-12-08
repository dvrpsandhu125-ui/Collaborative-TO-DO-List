package use_case.manage_dashboard.edit_color;

/**
 * The Input Data for the Edit Color Use Case.
 */

public class EditColorInputData {

  private final String userId;
  private final String color;

  /**
   * Creates input data for changing a user's color.
   *
   * @param userId the ID of the user whose color is being changed
   * @param color the new color
   */
  public EditColorInputData(String userId, String color) {
    this.userId = userId;
    this.color = color;
  }

  String getUserId() {
    return userId;
  }

  String getColor() {
    return color;
  }

}
