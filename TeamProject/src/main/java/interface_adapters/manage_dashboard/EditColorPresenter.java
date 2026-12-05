package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_color.EditColorOutputBoundary;
import use_case.manage_dashboard.edit_color.EditColorOutputData;


public class EditColorPresenter implements EditColorOutputBoundary {
    private final EditProfileViewModel editProfileViewModel;

    public EditColorPresenter(EditProfileViewModel editProfileViewModel) {
        this.editProfileViewModel = editProfileViewModel;
    }

    @Override
    public void prepareSuccessView(EditColorOutputData outputData) {
        editProfileViewModel.getState().setColor(outputData.getColor());
        editProfileViewModel.getState().setColorError("");
        editProfileViewModel.notifyColorChangeUpdate();
    }

    @Override
    public void prepareFailView(String error) {
        editProfileViewModel.getState().setColorError(error);
        editProfileViewModel.notifyColorChangeUpdate();
    }
}
