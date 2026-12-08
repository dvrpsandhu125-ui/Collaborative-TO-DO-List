package interface_adapters.logged_in;

import use_case.change_password.ChangePasswordInputBoundary;
import use_case.change_password.ChangePasswordInputData;

/**
 * Controller for the Change Password Use Case.
 */
public class ChangePasswordController {
  private final ChangePasswordInputBoundary userChangePasswordUseCaseInteractor;

  /**
   * Constructs a controller for the change password use case.
   *
   * @param userChangePasswordUseCaseInteractor the input boundary for changing passwords
   */
  public ChangePasswordController(ChangePasswordInputBoundary userChangePasswordUseCaseInteractor) {
    this.userChangePasswordUseCaseInteractor = userChangePasswordUseCaseInteractor;
  }

  /**
   * Executes the Change Password Use Case.
   *
   * @param password the new password
   * @param username the user whose password to change
   */
  public void execute(String password, String username) {
    final ChangePasswordInputData changePasswordInputData =
        new ChangePasswordInputData(username, password);

    userChangePasswordUseCaseInteractor.execute(changePasswordInputData);
  }
}