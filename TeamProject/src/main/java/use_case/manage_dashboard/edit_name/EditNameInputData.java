package use_case.manage_dashboard.edit_name;

/**
 * The Input Data for the Edit Name Use Case.
 */

public class EditNameInputData {

  private final String userId;
  private final String currentName;
  private final String newName;
  /**
   * Creates input data for changing a user's name.
   *
   * @param userId the ID of the user whose name is being changed
   * @param currentName the user's current name
   * @param newName the desired new name
   */

  public EditNameInputData(String userId, String currentName, String newName) {
    this.userId = userId;
    this.currentName = currentName;
    this.newName = newName;
  }

  String getUserId() {
    return userId;
  }

  String getCurrentName() {
    return currentName;
  }

  String getNewName() {
    return newName;
  }

}
