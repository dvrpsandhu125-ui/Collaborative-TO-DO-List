package use_case.create_edit_group.edit_group_name;

/**
 * Stores the output data produced by the Edit Group Name use case.
 */
public class EditGroupNameOutputData {
  private final String groupId;
  private final String newName;

  /**
   * Creates output data for a successful group name update.
   *
   * @param groupId the identifier of the updated group
   * @param newName the updated group name
   */

  public EditGroupNameOutputData(String groupId, String newName) {
    this.groupId = groupId;
    this.newName = newName;
  }

  /**
   * Returns the group ID.
   *
   * @return the identifier of the updated group
   */

  public String getGroupId() {
    return groupId;
  }

  public String getNewName() {
    return newName;
  }
}