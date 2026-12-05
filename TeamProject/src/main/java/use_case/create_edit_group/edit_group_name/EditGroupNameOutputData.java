package use_case.create_edit_group.edit_group_name;

public class EditGroupNameOutputData {
    private final String groupId;
    private final String newName;

    public EditGroupNameOutputData(String groupId, String newName) {
        this.groupId = groupId;
        this.newName = newName;
    }

    public String getGroupId() { return groupId; }
    public String getNewName() { return newName; }
}