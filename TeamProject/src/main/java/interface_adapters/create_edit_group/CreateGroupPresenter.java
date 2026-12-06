package interface_adapters.create_edit_group;

import use_case.create_edit_group.create_group.CreateGroupOutputBoundary;
import use_case.create_edit_group.create_group.CreateGroupOutputData;

public class CreateGroupPresenter implements CreateGroupOutputBoundary {
    private final GroupViewModel viewModel;
    private final Navigator navigator;

    public CreateGroupPresenter(GroupViewModel viewModel, Navigator navigator) {
        this.viewModel = viewModel;
        this.navigator = navigator;
    }

    @Override
    public void prepareSuccessView(CreateGroupOutputData outputData) {
        final GroupState state = viewModel.getState();
        state.getGroups().put(outputData.getGroupId(), outputData.getGroupName());
        state.setGroupName("");
        state.setError("");
        viewModel.fireStateChanged();
        navigator.navigateTo("manage groups");
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.getState().setError(errorMessage);
        viewModel.fireStateChanged();
    }
}