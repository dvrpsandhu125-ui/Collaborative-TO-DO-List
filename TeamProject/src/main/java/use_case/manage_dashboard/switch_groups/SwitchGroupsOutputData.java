package use_case.manage_dashboard.switch_groups;

/**
 * Output Data for the Switch Groups Use Case.
 */

public class SwitchGroupsOutputData {
    private final String groupId;
    private final String groupName;

    public SwitchGroupsOutputData(String groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
    }

    public String getGroupId() {
        return groupId;
    }

    public String getGroupName() {
        return groupName;
    }
}
