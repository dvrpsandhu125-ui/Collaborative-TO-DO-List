package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_password.EditPasswordOutputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordOutputData;

/**
 * Presents the results of the Edit Password use case.
 */
public class EditPasswordPresenter implements EditPasswordOutputBoundary {

  private final EditProfileViewModel editProfileViewModel;

  /**
   * Creates an EditPasswordPresenter.
   *
   * @param editProfileViewModel the view model for the edit profile view
   */
  public EditPasswordPresenter(EditProfileViewModel editProfileViewModel) {
    this.editProfileViewModel = editProfileViewModel;
  }

  @Override
  public void prepareSuccessView(EditPasswordOutputData outputData) {
    editProfileViewModel.getState().setPasswordError("");
    editProfileViewModel.notifyPasswordChangeUpdate();
  }

  @Override
  public void prepareFailView(String error) {
    editProfileViewModel.getState().setPasswordError(error);
    editProfileViewModel.notifyPasswordChangeUpdate();
  }
}
