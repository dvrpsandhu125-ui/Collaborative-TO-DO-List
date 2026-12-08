package interface_adapters.create_edit_group;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.create_edit_group.add_member.AddMemberOutputBoundary;
import use_case.create_edit_group.add_member.AddMemberOutputData;

/**
 * Presents the results of adding members to and leaving groups.
 *
 * <p>Updates the group and dashboard view models based on the use case results.
 */
public class AddMemberPresenter implements AddMemberOutputBoundary {
  private final GroupViewModel viewModel;
  private final DashboardViewModel dashboardViewModel;

  /**
   * Constructs a presenter for group membership operations.
   *
   * @param viewModel the view model for managing groups
   * @param dashboardViewModel the view model for the dashboard
   */
  public AddMemberPresenter(GroupViewModel viewModel, DashboardViewModel dashboardViewModel) {
    this.viewModel = viewModel;
    this.dashboardViewModel = dashboardViewModel;
  }

  @Override
  public void prepareSuccessView(AddMemberOutputData outputData) {
    final GroupState state = viewModel.getState();
    if (!state.getMembers().contains(outputData.getAddedUsername())) {
      state.getMembers().add(outputData.getAddedUsername());
    }
    state.setError("");
    viewModel.fireStateChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    viewModel.getState().setError(errorMessage);
    viewModel.fireStateChanged();
  }

  @Override
  public void prepareLeaveSuccessView(String groupId) {
    final GroupState state = viewModel.getState();

    state.getGroups().remove(groupId);
    state.getDraftGroupNames().remove(groupId);
    state.setError("");

    dashboardViewModel.getState().getGroups().remove(groupId);

    viewModel.clearHistory();
    viewModel.fireStateChanged();

    dashboardViewModel.notifyStateChanged();
  }
}