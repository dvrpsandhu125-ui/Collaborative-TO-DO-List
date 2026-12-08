package interface_adapters.logged_in;

import use_case.change_password.ChangePasswordOutputBoundary;
import use_case.change_password.ChangePasswordOutputData;

/**
 * The Presenter for the Change Password Use Case.
 */
public class ChangePasswordPresenter implements ChangePasswordOutputBoundary {

  private final LoggedInViewModel loggedInViewModel;

  /**
   * Constructs a presenter for the change password use case.
   *
   * @param loggedInViewModel the view model for the logged-in user
   */
  public ChangePasswordPresenter(LoggedInViewModel loggedInViewModel) {
    this.loggedInViewModel = loggedInViewModel;
  }

  @Override
  public void prepareSuccessView(ChangePasswordOutputData outputData) {
    loggedInViewModel.getState().setPassword("");
    loggedInViewModel.getState().setPasswordError(null);
    loggedInViewModel.notifyPasswordChangeUpdate();
  }

  @Override
  public void prepareFailView(String error) {
    loggedInViewModel.getState().setPasswordError(error);
    loggedInViewModel.notifyPasswordChangeUpdate();
  }
}