package use_case.create_edit_group.edit_group_name;

public class EditGroupNameInputData {
    private final String requesterUsername;
    private final String groupId;
    private final String newName;

    public EditGroupNameInputData(String requesterUsername, String groupId, String newName) {
        this.requesterUsername = requesterUsername;
        this.groupId = groupId;
        this.newName = newName;
    }

    public String getRequesterUsername() { return requesterUsername; }
    public String getGroupId() { return groupId; }
    public String getNewName() { return newName; }
}
