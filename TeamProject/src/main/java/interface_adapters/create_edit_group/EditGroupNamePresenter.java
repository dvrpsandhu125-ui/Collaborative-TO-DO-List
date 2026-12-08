package interface_adapters.create_edit_group;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputData;

/**
 * Presents the results of the edit group name use case.
 *
 * <p>Updates the group and dashboard view models upon a successful group name change
 * or displays an error message if the operation fails.
 */
public class EditGroupNamePresenter implements EditGroupNameOutputBoundary {
  private final GroupViewModel viewModel;
  private final DashboardViewModel dashboardViewModel;

  /**
   * Constructs a presenter for the edit group name use case.
   *
   * @param viewModel the view model for managing groups
   * @param dashboardViewModel the view model for the dashboard
   */
  public EditGroupNamePresenter(GroupViewModel viewModel, DashboardViewModel dashboardViewModel) {
    this.viewModel = viewModel;
    this.dashboardViewModel = dashboardViewModel;
  }

  @Override
  public void prepareSuccessView(EditGroupNameOutputData outputData) {
    final GroupState state = viewModel.getState();
    state.getGroups().put(outputData.getGroupId(), outputData.getNewName());
    state.setError("");
    viewModel.fireStateChanged();

    dashboardViewModel.getState().getGroups().put(outputData.getGroupId(), outputData.getNewName());
    dashboardViewModel.notifyStateChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    viewModel.getState().setError(errorMessage);
    viewModel.fireStateChanged();
  }
}