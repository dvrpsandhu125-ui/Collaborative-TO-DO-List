package use_case.create_edit_group.add_member;

import use_case.create_edit_group.GroupDataAccessInterface;
import entity.Group;
import use_case.create_edit_group.UserLookupInterface;

public class AddMemberInteractor implements AddMemberInputBoundary {
  private final GroupDataAccessInterface groupDataAccess;
  private final UserLookupInterface userLookup;
  private final AddMemberOutputBoundary presenter;

  public AddMemberInteractor(GroupDataAccessInterface groupDataAccess,
                             UserLookupInterface userLookup,
                             AddMemberOutputBoundary presenter) {
    this.groupDataAccess = groupDataAccess;
    this.userLookup = userLookup;
    this.presenter = presenter;
  }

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