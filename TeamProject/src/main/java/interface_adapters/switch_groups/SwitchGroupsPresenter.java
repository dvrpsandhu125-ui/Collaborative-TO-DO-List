package interface_adapters.switch_groups;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputBoundary;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputData;

public class SwitchGroupsPresenter implements SwitchGroupsOutputBoundary {

    private final DashboardViewModel dashboardViewModel;

    public SwitchGroupsPresenter(DashboardViewModel dashboardViewModel) {
        this.dashboardViewModel = dashboardViewModel;
    }

    @Override
    public void prepareSuccessView(SwitchGroupsOutputData outputData) {
        System.out.println("Entered group: " + outputData.getGroupName());

    }
}
