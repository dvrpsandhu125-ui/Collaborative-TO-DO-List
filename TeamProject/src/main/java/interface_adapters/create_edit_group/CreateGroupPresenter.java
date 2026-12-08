package interface_adapters.create_edit_group;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.create_edit_group.create_group.CreateGroupOutputBoundary;
import use_case.create_edit_group.create_group.CreateGroupOutputData;

/**
 * Presents the results of the create group use case.
 *
 * <p>Updates the group and dashboard view models and navigates to the
 * manage groups view upon successful group creation.
 */
public class CreateGroupPresenter implements CreateGroupOutputBoundary {
  private final GroupViewModel viewModel;
  private final DashboardViewModel dashboardViewModel;
  private final Navigator navigator;

  /**
   * Constructs a presenter for the create group use case.
   *
   * @param viewModel the view model for managing groups
   * @param dashboardViewModel the view model for the dashboard
   * @param navigator the navigator used to switch between views
   */
  public CreateGroupPresenter(GroupViewModel viewModel,
                              DashboardViewModel dashboardViewModel, Navigator navigator) {
    this.viewModel = viewModel;
    this.dashboardViewModel = dashboardViewModel;
    this.navigator = navigator;
  }

  @Override
  public void prepareSuccessView(CreateGroupOutputData outputData) {
    final GroupState state = viewModel.getState();
    state.getGroups().put(outputData.getGroupId(), outputData.getGroupName());
    state.setGroupName("");
    state.setError("");
    viewModel.fireStateChanged();
    dashboardViewModel.getState().getGroups().put(outputData.getGroupId(),
        outputData.getGroupName());
    dashboardViewModel.notifyStateChanged();
    navigator.navigateTo("manage groups");
  }

  @Override
  public void prepareFailView(String errorMessage) {
    viewModel.getState().setError(errorMessage);
    viewModel.fireStateChanged();
  }
}