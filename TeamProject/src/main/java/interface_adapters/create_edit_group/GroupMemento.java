package interface_adapters.create_edit_group;

public class GroupMemento {

    private final String groupName;

    public GroupMemento(GroupState state) {
        this.groupName = state.getGroupName();
    }

    public String getGroupName() {
        return groupName;
    }
}
