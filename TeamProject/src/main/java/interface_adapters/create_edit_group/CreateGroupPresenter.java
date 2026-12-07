package interface_adapters.create_edit_group;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.create_edit_group.create_group.CreateGroupOutputBoundary;
import use_case.create_edit_group.create_group.CreateGroupOutputData;

public class CreateGroupPresenter implements CreateGroupOutputBoundary {
    private final GroupViewModel viewModel;
    private final DashboardViewModel dashboardViewModel;
    private final Navigator navigator;

    public CreateGroupPresenter(GroupViewModel viewModel, DashboardViewModel dashboardViewModel, Navigator navigator) {
        this.viewModel = viewModel;
        this.dashboardViewModel= dashboardViewModel;
        this.navigator = navigator;
    }

    @Override
    public void prepareSuccessView(CreateGroupOutputData outputData) {
        final GroupState state = viewModel.getState();
        state.getGroups().put(outputData.getGroupId(), outputData.getGroupName());
        state.setGroupName("");
        state.setError("");
        viewModel.fireStateChanged();
        dashboardViewModel.getState().getGroups().put(outputData.getGroupId(), outputData.getGroupName());
        dashboardViewModel.notifyStateChanged();
        navigator.navigateTo("manage groups");
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.getState().setError(errorMessage);
        viewModel.fireStateChanged();
    }
}