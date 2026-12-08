package use_case.create_edit_group.edit_group_name;

public interface EditGroupNameOutputBoundary {
  /**
   * Prepares the view after a group name has been successfully updated.
   *
   * @param outputData the result of the edit group name operation
   */
  void prepareSuccessView(EditGroupNameOutputData outputData);

  /**
   * Prepares the view when editing the group name fails.
   *
   * @param errorMessage the reason the operation failed
   */

  void prepareFailView(String errorMessage);
}

