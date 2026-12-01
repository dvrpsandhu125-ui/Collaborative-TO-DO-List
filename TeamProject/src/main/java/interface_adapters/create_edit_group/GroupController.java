package interface_adapters.create_edit_group;

import use_case.create_edit_group.add_member.AddMemberInputBoundary;
import use_case.create_edit_group.add_member.AddMemberInputData;
import use_case.create_edit_group.create_group.CreateGroupInputBoundary;
import use_case.create_edit_group.create_group.CreateGroupInputData;
import use_case.create_edit_group.edit_group_name.EditGroupNameInputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameInputData;

/** One controller for the three group use cases; split per use case if your team prefers. */
public class GroupController {
    private final CreateGroupInputBoundary createGroup;
    private final AddMemberInputBoundary addMember;
    private final EditGroupNameInputBoundary editGroupName;

    public GroupController(CreateGroupInputBoundary createGroup,
                           AddMemberInputBoundary addMember,
                           EditGroupNameInputBoundary editGroupName) {
        this.createGroup = createGroup;
        this.addMember = addMember;
        this.editGroupName = editGroupName;
    }

    public void createGroup(String username, String groupName) {
        createGroup.execute(new CreateGroupInputData(username, groupName));
    }

    public void addMember(String requester, String groupId, String usernameToAdd) {
        addMember.execute(new AddMemberInputData(requester, groupId, usernameToAdd));
    }

    public void editGroupName(String requester, String groupId, String newName) {
        editGroupName.execute(new EditGroupNameInputData(requester, groupId, newName));
    }
}


