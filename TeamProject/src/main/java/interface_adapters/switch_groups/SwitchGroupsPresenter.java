package interface_adapters.switch_groups;

import interface_adapters.manage_dashboard.DashboardViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.ViewManagerModel;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputBoundary;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputData;

public class SwitchGroupsPresenter implements SwitchGroupsOutputBoundary {

    private final DashboardViewModel dashboardViewModel;
    private final TaskTableViewModel taskTableViewModel;
    private final ViewManagerModel viewManagerModel;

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
