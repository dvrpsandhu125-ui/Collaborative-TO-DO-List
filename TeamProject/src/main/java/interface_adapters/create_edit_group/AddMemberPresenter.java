package interface_adapters.create_edit_group;

import use_case.create_edit_group.add_member.AddMemberOutputBoundary;
import use_case.create_edit_group.add_member.AddMemberOutputData;

public class AddMemberPresenter implements AddMemberOutputBoundary {
    private final GroupViewModel viewModel;

    public AddMemberPresenter(GroupViewModel viewModel) {
        this.viewModel = viewModel;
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
}