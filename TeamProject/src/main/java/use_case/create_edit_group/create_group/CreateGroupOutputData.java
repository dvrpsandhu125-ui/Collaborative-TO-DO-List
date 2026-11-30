package use_case.create_edit_group.create_group;

public class CreateGroupOutputData {
    private final String groupId;
    private final String groupName;

    public CreateGroupOutputData(String groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
    }

    public String getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
}