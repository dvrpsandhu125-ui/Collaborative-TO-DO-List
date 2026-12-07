package interface_adapters.create_edit_group;

import interface_adapters.manage_dashboard.DashboardViewModel;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputData;

public class EditGroupNamePresenter implements EditGroupNameOutputBoundary {
    private final GroupViewModel viewModel;
    private final DashboardViewModel dashboardViewModel;

    public EditGroupNamePresenter(GroupViewModel viewModel, DashboardViewModel dashboardViewModel) {
        this.viewModel = viewModel;
        this.dashboardViewModel= dashboardViewModel;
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
