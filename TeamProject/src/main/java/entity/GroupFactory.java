package entity;

/**
 * Creates new group entities.
 */
public class GroupFactory {

  /**
   * Creates a new group with the specified name and administrator.
   *
   * @param groupName the name of the group
   * @param groupId the id of the group administrator
   * @return the newly created group
   */
  public Group create(String groupName, String groupId) {
    return new Group(groupName, groupId);
  }
}