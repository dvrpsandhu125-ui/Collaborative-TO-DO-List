package use_case.change_password;

import entity.User;
import entity.UserFactory;

/**
 * The Change Password Interactor.
 */
public class ChangePasswordInteractor implements ChangePasswordInputBoundary {
  private final ChangePasswordUserDataAccessInterface userDataAccessObject;
  private final ChangePasswordOutputBoundary userPresenter;
  private final UserFactory userFactory;

  /**
   * Creates a ChangePasswordInteractor.
   *
   * @param changePasswordDataAccessInterface provides access to user data
   * @param changePasswordOutputBoundary presents the result of the change password use case
   * @param userFactory creates user entities
   */

  public ChangePasswordInteractor(
          ChangePasswordUserDataAccessInterface changePasswordDataAccessInterface,
          ChangePasswordOutputBoundary changePasswordOutputBoundary,
          UserFactory userFactory) {
    this.userDataAccessObject = changePasswordDataAccessInterface;
    this.userPresenter = changePasswordOutputBoundary;
    this.userFactory = userFactory;
  }

  @Override
  public void execute(ChangePasswordInputData changePasswordInputData) {
    if ("".equals(changePasswordInputData.getPassword())) {
      userPresenter.prepareFailView("New password cannot be empty");
    } else {
      User existingUser = userDataAccessObject.get(
          changePasswordInputData.getUsername()
      );

      if (existingUser == null) {
        userPresenter.prepareFailView("User not found.");
        return;
      }

      User user = userFactory.create(
          existingUser.getUserId(),
          existingUser.getName(),
          changePasswordInputData.getPassword(),
          existingUser.getColor()
      );

      userDataAccessObject.changePassword(user);

      final ChangePasswordOutputData changePasswordOutputData =
              new ChangePasswordOutputData(user.getName());
      userPresenter.prepareSuccessView(changePasswordOutputData);
    }
  }
}
