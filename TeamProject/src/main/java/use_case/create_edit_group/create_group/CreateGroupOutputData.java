package use_case.create_edit_group.create_group;

/**
 * Stores the output data produced by the Create Group use case.
 */

public class CreateGroupOutputData {
  private final String groupId;
  private final String groupName;

  /**
   * Creates output data for a successfully created group.
   *
   * @param groupId the identifier of the created group
   * @param groupName the name of the created group
   */

  public CreateGroupOutputData(String groupId, String groupName) {
    this.groupId = groupId;
    this.groupName = groupName;
  }

  /**
   * Returns the group ID.
   *
   * @return the identifier of the group
   */

  public String getGroupId() {
    return groupId;
  }

  public String getGroupName() {
    return groupName;
  }
}