package interface_adapters.switch_groups;

import interface_adapters.ViewManagerModel;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputBoundary;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputData;

/**
 * Presents the result of the Switch Groups use case by updating the relevant view models
 * and navigating to the task table view.
 */
public class SwitchGroupsPresenter implements SwitchGroupsOutputBoundary {

  private final DashboardViewModel dashboardViewModel;
  private final TaskTableViewModel taskTableViewModel;
  private final ViewManagerModel viewManagerModel;

  /**
   * Creates a SwitchGroupsPresenter.
   *
   * @param dashboardViewModel stores the state of the dashboard view
   * @param taskTableViewModel stores the state of the task table view
   * @param viewManagerModel manages navigation between views
   */
  public SwitchGroupsPresenter(DashboardViewModel dashboardViewModel,
                               TaskTableViewModel taskTableViewModel,
                               ViewManagerModel viewManagerModel) {
    this.dashboardViewModel = dashboardViewModel;
    this.taskTableViewModel = taskTableViewModel;
    this.viewManagerModel = viewManagerModel;
  }

  @Override
  public void prepareSuccessView(SwitchGroupsOutputData outputData) {
    taskTableViewModel.getState().setGroupId(outputData.getGroupId());
    taskTableViewModel.getState()
        .setAvailableMembers(outputData.getMembers());
    taskTableViewModel.notifyStateChanged();

    viewManagerModel.setState("task table");
    viewManagerModel.notifyViewChanged();

  }
}
