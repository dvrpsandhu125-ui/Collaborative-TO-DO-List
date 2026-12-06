package interface_adapters.create_edit_group;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupState {
    private String username = "";                 // logged-in user
    private String groupId = "";                  // group being invited to
    private String groupName = "";
    private final List<String> members = new ArrayList<>();
    private final Map<String, String> groups = new LinkedHashMap<>(); // id -> name
    private String error = "";

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public List<String> getMembers() { return members; }
    public Map<String, String> getGroups() { return groups; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error == null ? "" : error; }
    public GroupMemento createMemento() {
        return new GroupMemento(this);
    }
    public void restoreMemento(GroupMemento memento) {
        this.groupName = memento.getGroupName();
    }
}
