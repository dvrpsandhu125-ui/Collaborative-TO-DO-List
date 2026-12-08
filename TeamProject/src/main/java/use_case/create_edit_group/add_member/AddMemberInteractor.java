package use_case.create_edit_group.add_member;

import entity.Group;
import use_case.create_edit_group.GroupDataAccessInterface;
import use_case.create_edit_group.UserLookupInterface;

/**
 * Implements the use cases for adding members to and leaving a group.
 */

public class AddMemberInteractor implements AddMemberInputBoundary {
  private final GroupDataAccessInterface groupDataAccess;
  private final UserLookupInterface userLookup;
  private final AddMemberOutputBoundary presenter;

  /**
   * Creates an AddMemberInteractor.
   *
   * @param groupDataAccess provides access to group data
   * @param userLookup checks whether a username exists
   * @param presenter presents the results of group membership operations
   */

  public AddMemberInteractor(GroupDataAccessInterface groupDataAccess,
                             UserLookupInterface userLookup,
                             AddMemberOutputBoundary presenter) {
    this.groupDataAccess = groupDataAccess;
    this.userLookup = userLookup;
    this.presenter = presenter;
  }
  /**
   * Adds a user to the specified group after validating the request.
   *
   * @param inputData the information required to add a member
   */

  @Override
  public void execute(AddMemberInputData inputData) {
    final Group group = groupDataAccess.get(inputData.getGroupId());
    final String target = inputData.getUsernameToAdd() == null
        ? "" : inputData.getUsernameToAdd().trim();

    if (group == null) {
      presenter.prepareFailView("Group not found.");
    } else if (!group.isMember(inputData.getRequesterUsername())) {
      presenter.prepareFailView("Only group members can add other users.");
    } else if (!userLookup.existsByUsername(target)) {
      presenter.prepareFailView("User \"" + target + "\" does not exist. Please try again.");
    } else if (group.isMember(target)) {
      presenter.prepareFailView("\"" + target + "\" is already in this group.");
    } else {
      group.addMember(target);
      try {
        groupDataAccess.save(group);
      } catch (RuntimeException e) {
        presenter.prepareFailView("The member could not be added. Please try again.");
        return;
      }
      presenter.prepareSuccessView(new AddMemberOutputData(group.getId(), target));
    }
  }

  /**
   * Removes a non-admin member from the specified group.
   *
   * @param requesterUsername the username of the member leaving
   * @param groupId the identifier of the group
   */
  @Override
  public void leaveGroup(String requesterUsername, String groupId) {
    final Group group = groupDataAccess.get(groupId);

    if (group == null) {
      presenter.prepareFailView("Group not found.");
    } else if (!group.isMember(requesterUsername)) {
      presenter.prepareFailView("You are not a member of this group.");
    } else if (group.getAdminUsername().equals(requesterUsername)) {
      presenter.prepareFailView("The group admin cannot leave the group.");
    } else {
      group.removeMember(requesterUsername);

      try {
        groupDataAccess.save(group);
      } catch (RuntimeException e) {
        group.addMember(requesterUsername);
        presenter.prepareFailView("Could not leave the group.");
        return;
      }

      presenter.prepareLeaveSuccessView(groupId);
    }
  }
}