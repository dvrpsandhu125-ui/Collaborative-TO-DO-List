package use_case.create_edit_group.add_member;

/**
 * Output boundary for adding members to and leaving a group.
 */

public interface AddMemberOutputBoundary {
  /**
   * Prepares the view after a member has been successfully added.
   *
   * @param outputData the result of the add member operation
   */
  void prepareSuccessView(AddMemberOutputData outputData);

  /**
   * Prepares the view when a membership operation fails.
   *
   * @param errorMessage the reason the operation failed
   */

  void prepareFailView(String errorMessage);
  /**
   * Prepares the view after a member has successfully left a group.
   *
   * @param groupId the identifier of the group that was left
   */

  void prepareLeaveSuccessView(String groupId);
}