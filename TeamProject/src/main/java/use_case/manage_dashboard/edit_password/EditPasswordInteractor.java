package use_case.manage_dashboard.edit_password;

import entity.User;
import entity.UserFactory;

/**
 * Implements the Edit Password use case.
 */
public class EditPasswordInteractor implements EditPasswordInputBoundary {
  private final EditPasswordUserDataAccessInterface userDataAccessObject;
  private final EditPasswordOutputBoundary userPresenter;
  private final UserFactory userFactory;

  /**
   * Creates an EditPasswordInteractor.
   *
   * @param editPasswordUserDataAccessInterface provides access to user data
   * @param userPresenter presents the result of the edit password operation
   * @param userFactory creates updated User objects
   */

  public EditPasswordInteractor(
          EditPasswordUserDataAccessInterface editPasswordUserDataAccessInterface,
                                EditPasswordOutputBoundary userPresenter,
                                UserFactory userFactory) {
    this.userDataAccessObject = editPasswordUserDataAccessInterface;
    this.userPresenter = userPresenter;
    this.userFactory = userFactory;
  }

  /**
   * Validates the new password and updates the user's password.
   *
   * @param editPasswordInputData the information required to update the password
   */
  @Override
  public void execute(EditPasswordInputData editPasswordInputData) {

    // 1st case: No password was typed.
    if ("".equals(editPasswordInputData.getPassword())) {
      userPresenter.prepareFailView("No password was ever chosen.");
    } else {
      final User existing = userDataAccessObject.get(editPasswordInputData.getUserId());
      final User updated = userFactory.create(
          existing.getUserId(),
          existing.getName(),
          editPasswordInputData.getPassword(),
          existing.getColor());

      userDataAccessObject.updatePassword(updated);

      final EditPasswordOutputData editPasswordOutputData =
              new EditPasswordOutputData(updated.getPassword());
      userPresenter.prepareSuccessView(editPasswordOutputData);

    }
  }
}
