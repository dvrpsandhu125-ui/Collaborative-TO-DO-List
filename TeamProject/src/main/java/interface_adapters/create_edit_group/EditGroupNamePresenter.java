package interface_adapters.create_edit_group;

import use_case.create_edit_group.edit_group_name.EditGroupNameOutputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputData;

public class EditGroupNamePresenter implements EditGroupNameOutputBoundary {
    private final GroupViewModel viewModel;

    public EditGroupNamePresenter(GroupViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(EditGroupNameOutputData outputData) {
        final GroupState state = viewModel.getState();
        state.getGroups().put(outputData.getGroupId(), outputData.getNewName());
        state.setError("");
        viewModel.fireStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.getState().setError(errorMessage);
        viewModel.fireStateChanged();
    }
}
