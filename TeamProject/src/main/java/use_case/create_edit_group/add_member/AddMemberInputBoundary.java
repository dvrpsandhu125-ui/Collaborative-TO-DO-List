package use_case.create_edit_group.add_member;

/**
 * Input boundary for adding members to a group and leaving a group.
 */
public interface AddMemberInputBoundary {
  /**
   * Adds a member to a group.
   *
   * @param inputData the information required to add a member
   */
  void execute(AddMemberInputData inputData);

  /**
   * Removes a member from a group.
   *
   * @param requesterUsername the username of the member leaving
   * @param groupId the identifier of the group
   */
  void leaveGroup(String requesterUsername, String groupId);
}