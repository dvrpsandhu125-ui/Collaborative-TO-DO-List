package use_case.manage_dashboard.switch_groups;

/**
 * Stores the input data required for the Switch Groups use case.
 */
public class SwitchGroupsInputData {
  private final String groupId;

  /**
   * Creates input data for switching to a group.
   *
   * @param groupId the ID of the group to switch to
   */
  public SwitchGroupsInputData(String groupId) {
    this.groupId = groupId;
  }

  // pre condition: user is logged in

  String getGroupId() {
    return groupId;
  }
}
