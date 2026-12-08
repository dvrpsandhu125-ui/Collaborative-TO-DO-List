package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_color.EditColorOutputBoundary;
import use_case.manage_dashboard.edit_color.EditColorOutputData;

/**
 * Presents the results of the Edit Color use case.
 */
public class EditColorPresenter implements EditColorOutputBoundary {
  private final EditProfileViewModel editProfileViewModel;
  private final DashboardViewModel dashboardViewModel;

  /**
   * Creates an EditColorPresenter.
   *
   * @param editProfileViewModel the view model for the edit profile view
   * @param dashboardViewModel the view model for the dashboard
   */
  public EditColorPresenter(
          EditProfileViewModel editProfileViewModel,
          DashboardViewModel dashboardViewModel) {
    this.editProfileViewModel = editProfileViewModel;
    this.dashboardViewModel = dashboardViewModel;
  }

  @Override
  public void prepareSuccessView(EditColorOutputData outputData) {
    editProfileViewModel.getState().setColor(outputData.getColor());
    editProfileViewModel.getState().setColorError("");
    editProfileViewModel.notifyColorChangeUpdate();

    dashboardViewModel.getState().setColor(outputData.getColor());
    dashboardViewModel.notifyStateChanged();
  }

  @Override
  public void prepareFailView(String error) {
    editProfileViewModel.getState().setColorError(error);
    editProfileViewModel.notifyColorChangeUpdate();
  }
}
