package use_case.create_edit_group.edit_group_name;

/**
 * Input boundary for the Edit Group Name use case.
 */
public interface EditGroupNameInputBoundary {

  /**
   * Updates a group's name using the supplied input data.
   *
   * @param inputData the information required to edit the group name
   */
  void execute(EditGroupNameInputData inputData);
}
