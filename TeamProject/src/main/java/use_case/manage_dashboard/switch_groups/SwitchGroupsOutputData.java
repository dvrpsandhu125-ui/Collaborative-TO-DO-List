package use_case.manage_dashboard.switch_groups;

import java.util.List;

/**
 * Output Data for the Switch Groups Use Case.
 */

public class SwitchGroupsOutputData {
  private final String groupId;
  private final String groupName;
  private final List<String> members;

  /**
   * Creates output data for the selected group.
   *
   * @param groupId the ID of the selected group
   * @param groupName the name of the selected group
   * @param members the members belonging to the selected group
   */
  public SwitchGroupsOutputData(String groupId, String groupName, List<String> members) {
    this.groupId = groupId;
    this.groupName = groupName;
    this.members = members;
  }

  public String getGroupId() {
    return groupId;
  }

  public String getGroupName() {
    return groupName;
  }

  public List<String> getMembers() {
    return members;
  }
}
