package use_case.create_edit_group.create_group;

public interface CreateGroupOutputBoundary {

  /**
   * Prepares the view after a group has been successfully created.
   *
   * @param outputData the result of the create group operation
   */
  void prepareSuccessView(CreateGroupOutputData outputData);

  /**
   * Prepares the view when group creation fails.
   *
   * @param errorMessage the reason group creation failed
   */

  void prepareFailView(String errorMessage);
}
