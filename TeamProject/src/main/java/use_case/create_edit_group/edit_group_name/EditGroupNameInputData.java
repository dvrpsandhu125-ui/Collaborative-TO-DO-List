package use_case.create_edit_group.edit_group_name;

/**
 * Stores the input data required to edit a group's name.
 */
public class EditGroupNameInputData {
  private final String requesterUsername;
  private final String groupId;
  private final String newName;

  /**
   * Creates input data for editing a group's name.
   *
   * @param requesterUsername the username of the person requesting the change
   * @param groupId the identifier of the group being edited
   * @param newName the new name for the group
   */

  public EditGroupNameInputData(String requesterUsername, String groupId, String newName) {
    this.requesterUsername = requesterUsername;
    this.groupId = groupId;
    this.newName = newName;
  }

  /**
   * Returns the requester's username.
   *
   * @return the username of the person requesting the change
   */

  public String getRequesterUsername() {
    return requesterUsername;
  }

  public String getGroupId() {
    return groupId;
  }

  public String getNewName() {
    return newName;
  }
}
