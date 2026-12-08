package interface_adapters.create_edit_group;

import use_case.create_edit_group.add_member.AddMemberInputBoundary;
import use_case.create_edit_group.add_member.AddMemberInputData;
import use_case.create_edit_group.create_group.CreateGroupInputBoundary;
import use_case.create_edit_group.create_group.CreateGroupInputData;
import use_case.create_edit_group.edit_group_name.EditGroupNameInputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameInputData;

/**
 * Handles user requests related to group creation and management.
 *
 * <p>Passes user input to the appropriate use case input boundaries.
 */
public class GroupController {
  private final CreateGroupInputBoundary createGroup;
  private final AddMemberInputBoundary addMember;
  private final EditGroupNameInputBoundary editGroupName;

  /**
   * Constructs a controller for group management operations.
   *
   * @param createGroup the input boundary for creating groups
   * @param addMember the input boundary for managing group membership
   * @param editGroupName the input boundary for editing group names
   */
  public GroupController(CreateGroupInputBoundary createGroup,
                         AddMemberInputBoundary addMember,
                         EditGroupNameInputBoundary editGroupName) {
    this.createGroup = createGroup;
    this.addMember = addMember;
    this.editGroupName = editGroupName;
  }

  /**
   * Executes the create group use case.
   *
   * @param username the username of the group creator
   * @param groupName the name of the new group
   */
  public void createGroup(String username, String groupName) {
    createGroup.execute(new CreateGroupInputData(username, groupName));
  }

  /**
   * Executes the add member use case.
   *
   * @param requester the username of the user requesting the operation
   * @param groupId the identifier of the group
   * @param usernameToAdd the username of the member to add
   */
  public void addMember(String requester, String groupId, String usernameToAdd) {
    addMember.execute(new AddMemberInputData(requester, groupId, usernameToAdd));
  }

  /**
   * Executes the edit group name use case.
   *
   * @param requester the username of the user requesting the name change
   * @param groupId the identifier of the group
   * @param newName the new name of the group
   */
  public void editGroupName(String requester, String groupId, String newName) {
    editGroupName.execute(new EditGroupNameInputData(requester, groupId, newName));
  }

  /**
   * Handles a request to leave a group.
   *
   * @param requester the username of the user leaving the group
   * @param groupId the identifier of the group
   */
  public void leaveGroup(String requester, String groupId) {
    addMember.leaveGroup(requester, groupId);
  }
}