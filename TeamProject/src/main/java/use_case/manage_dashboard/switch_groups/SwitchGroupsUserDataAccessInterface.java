package use_case.manage_dashboard.switch_groups;

import entity.Group;

/**
 * Defines data access operations for the Switch Groups use case.
 */
public interface SwitchGroupsUserDataAccessInterface {
  /**
   * Returns the group that the user selected.
   *
   * @param groupId the group the user selected.
   */
  Group getGroup(String groupId);
}
