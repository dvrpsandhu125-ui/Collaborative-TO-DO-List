package use_case.create_edit_group.add_member;

/**
 * Stores the input data required to add a member to a group.
 */
public class AddMemberInputData {
  private final String requesterUsername;
  private final String groupId;
  private final String usernameToAdd;

  /**
   * Creates input data for adding a member to a group.
   *
   * @param requesterUsername the username of the person adding the member
   * @param groupId the identifier of the group
   * @param usernameToAdd the username of the person being added
   */

  public AddMemberInputData(String requesterUsername, String groupId, String usernameToAdd) {
    this.requesterUsername = requesterUsername;
    this.groupId = groupId;
    this.usernameToAdd = usernameToAdd;
  }

  /**
   * Returns the username of the requester.
   *
   * @return the requester's username
   */

  public String getRequesterUsername() {
    return requesterUsername;
  }

  public String getGroupId() {
    return groupId;
  }

  public String getUsernameToAdd() {
    return usernameToAdd;
  }
}
