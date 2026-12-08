package use_case.manage_dashboard.edit_name;

import entity.User;
import entity.UserFactory;

/**
 * The Manage Dashboard Interactor.
 */

public class EditNameInteractor implements EditNameInputBoundary {
  private final EditNameUserDataAccessInterface userDataAccessObject;
  private final EditNameOutputBoundary userPresenter;
  private final UserFactory userFactory;
  /**
   * Creates an EditNameInteractor.
   *
   * @param editNameUserDataAccessInterface provides access to user data
   * @param userPresenter presents the result of the edit name operation
   * @param userFactory creates updated User objects
   */

  public EditNameInteractor(EditNameUserDataAccessInterface editNameUserDataAccessInterface,
                            EditNameOutputBoundary userPresenter,
                            UserFactory userFactory) {
    this.userDataAccessObject = editNameUserDataAccessInterface;
    this.userPresenter = userPresenter;
    this.userFactory = userFactory;
  }

  @Override
  public void execute(EditNameInputData editNameInputData) {
    // final User user = userDataAccessObject.get(editColorInputData.getUsername());

    // 1st Case: No name was inputted
    if ("".equals(editNameInputData.getNewName())) {
      userPresenter.prepareFailView("New name is empty.");
    } else if (userDataAccessObject.usernameTaken(editNameInputData.getNewName())
            && !editNameInputData.getNewName().equals(editNameInputData.getCurrentName())) {
      userPresenter.prepareFailView(
              editNameInputData.getNewName() + ": Username is already taken.");
    } else {
      final User existing = userDataAccessObject.get(editNameInputData.getUserId());
      final User updated = userFactory.create(
          existing.getUserId(),
          editNameInputData.getNewName(),
          existing.getPassword(),
          existing.getColor());

      userDataAccessObject.update(updated);

      final EditNameOutputData editNameOutputData = new EditNameOutputData(updated.getName());
      userPresenter.prepareSuccessView(editNameOutputData);

    }
  }
}
