package use_case.create_edit_group.create_group;

import entity.Group;
import use_case.create_edit_group.GroupDataAccessInterface;

/**
 * Implements the Create Group use case.
 */
public class CreateGroupInteractor implements CreateGroupInputBoundary {
  private final GroupDataAccessInterface groupDataAccess;
  private final CreateGroupOutputBoundary presenter;

  /**
   * Creates a CreateGroupInteractor.
   *
   * @param groupDataAccess provides access to group data
   * @param presenter presents the result of the create group use case
   */

  public CreateGroupInteractor(
          GroupDataAccessInterface groupDataAccess,
          CreateGroupOutputBoundary presenter) {
    this.groupDataAccess = groupDataAccess;
    this.presenter = presenter;
  }

  /**
   * Validates the group name and creates a new group.
   *
   * @param inputData the information required to create the group
   */

  @Override
  public void execute(CreateGroupInputData inputData) {
    final String name = inputData.getGroupName() == null ? "" : inputData.getGroupName().trim();

    if (name.isEmpty()) {
      presenter.prepareFailView("Group name cannot be empty.");
    } else if (name.length() > Group.MAX_NAME_LENGTH) {
      presenter.prepareFailView(
              "Group name cannot exceed " + Group.MAX_NAME_LENGTH + " characters.");
    } else {
      final Group group = new Group(name, inputData.getUsername());
      try {
        groupDataAccess.save(group);
      } catch (RuntimeException e) {
        presenter.prepareFailView("The group could not be saved. Please try again.");
        return;
      }
      presenter.prepareSuccessView(new CreateGroupOutputData(group.getId(), group.getName()));
    }
  }
}

