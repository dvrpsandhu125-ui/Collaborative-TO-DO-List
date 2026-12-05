package use_case.manage_dashboard.switch_groups;

public class SwitchGroupsInputData {
    private final String groupId;

    public SwitchGroupsInputData(String groupId){
        this.groupId = groupId;
    }

    // pre condition: user is logged in

    String getGroupId(){return groupId; }
}
