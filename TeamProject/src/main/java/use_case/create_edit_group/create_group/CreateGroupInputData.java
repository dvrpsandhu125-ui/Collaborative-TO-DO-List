package use_case.create_edit_group.create_group;

/**
 * Stores the input data required to create a group.
 */
public class CreateGroupInputData {
  private final String username;
  private final String groupName;

  /**
   * Creates input data for creating a group.
   *
   * @param username the username of the group creator
   * @param groupName the name of the new group
   */

  public CreateGroupInputData(String username, String groupName) {
    this.username = username;
    this.groupName = groupName;
  }

  /**
   * Returns the creator's username.
   *
   * @return the username of the group creator
   */

  public String getUsername() {
    return username;
  }
  /**
   * Returns the group name.
   *
   * @return the name of the group
   */

  public String getGroupName() {
    return groupName;
  }
}