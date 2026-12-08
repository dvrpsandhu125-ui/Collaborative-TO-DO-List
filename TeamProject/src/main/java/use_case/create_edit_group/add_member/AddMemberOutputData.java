package use_case.create_edit_group.add_member;

/**
 * Stores the output data produced after adding a member to a group.
 */
public class AddMemberOutputData {
  private final String groupId;
  private final String addedUsername;

  /**
   * Creates output data for a successful add member operation.
   *
   * @param groupId the identifier of the group
   * @param addedUsername the username of the added member
   */

  public AddMemberOutputData(String groupId, String addedUsername) {
    this.groupId = groupId;
    this.addedUsername = addedUsername;
  }

  /**
   * Returns the group ID.
   *
   * @return the identifier of the group
   */

  public String getGroupId() {
    return groupId;
  }

  /**
   * Returns the username of the added member.
   *
   * @return the added member's username
   */

  public String getAddedUsername() {
    return addedUsername;
  }
}
