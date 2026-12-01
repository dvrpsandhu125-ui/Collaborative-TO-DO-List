package use_case.create_edit_group.add_member;

public class AddMemberInputData {
    private final String requesterUsername;
    private final String groupId;
    private final String usernameToAdd;

    public AddMemberInputData(String requesterUsername, String groupId, String usernameToAdd) {
        this.requesterUsername = requesterUsername;
        this.groupId = groupId;
        this.usernameToAdd = usernameToAdd;
    }

    public String getRequesterUsername() { return requesterUsername; }
    public String getGroupId() { return groupId; }
    public String getUsernameToAdd() { return usernameToAdd; }
}
