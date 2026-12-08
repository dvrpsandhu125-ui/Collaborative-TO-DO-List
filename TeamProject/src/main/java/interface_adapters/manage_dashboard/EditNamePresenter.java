package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_name.EditNameOutputBoundary;
import use_case.manage_dashboard.edit_name.EditNameOutputData;

/**
 * Presents the results of the Edit Name use case.
 */
public class EditNamePresenter implements EditNameOutputBoundary {

  private final EditProfileViewModel editProfileViewModel;
  private final DashboardViewModel dashboardViewModel;

  /**
   * Creates an EditNamePresenter.
   *
   * @param editProfileViewModel the view model for the edit profile view
   * @param dashboardViewModel the view model for the dashboard
   */
  public EditNamePresenter(EditProfileViewModel editProfileViewModel,
                           DashboardViewModel dashboardViewModel) {
    this.editProfileViewModel = editProfileViewModel;
    this.dashboardViewModel = dashboardViewModel;
  }

  @Override
  public void prepareSuccessView(EditNameOutputData outputData) {
    editProfileViewModel.getState().setName(outputData.getUsername());
    editProfileViewModel.getState().setNameError("");
    editProfileViewModel.notifyUsernameChangeUpdate();

    dashboardViewModel.getState().setUsername(outputData.getUsername());
    dashboardViewModel.notifyStateChanged();
  }

  @Override
  public void prepareFailView(String error) {
    editProfileViewModel.getState().setNameError(error);
    editProfileViewModel.notifyUsernameChangeUpdate();
  }
}
