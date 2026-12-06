package use_case.create_edit_group.create_group;

public class CreateGroupInputData {
    private final String username;
    private final String groupName;

    public CreateGroupInputData(String username, String groupName) {
        this.username = username;
        this.groupName = groupName;
    }

    public String getUsername() { return username; }
    public String getGroupName() { return groupName; }
}