package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_password.EditPasswordOutputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordOutputData;


public class EditPasswordPresenter implements EditPasswordOutputBoundary{

    private final EditProfileViewModel editProfileViewModel;

    public EditPasswordPresenter(EditProfileViewModel editProfileViewModel) {
        this.editProfileViewModel = editProfileViewModel;
    }

    @Override
    public void prepareSuccessView(EditPasswordOutputData outputData) {
        editProfileViewModel.getState().setPasswordError("");
        editProfileViewModel.notifyPasswordChangeUpdate();
    }

    @Override
    public void prepareFailView(String error) {
        editProfileViewModel.getState().setPasswordError(error);
        editProfileViewModel.notifyPasswordChangeUpdate();
    }
}
