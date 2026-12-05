package use_case.create_edit_group.add_member;

public class AddMemberOutputData {
    private final String groupId;
    private final String addedUsername;

    public AddMemberOutputData(String groupId, String addedUsername) {
        this.groupId = groupId;
        this.addedUsername = addedUsername;
    }

    public String getGroupId() { return groupId; }
    public String getAddedUsername() { return addedUsername; }
}
