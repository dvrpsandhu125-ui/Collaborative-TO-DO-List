package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_color.EditColorOutputBoundary;
import use_case.manage_dashboard.edit_color.EditColorOutputData;


public class EditColorPresenter implements EditColorOutputBoundary {
    private final EditProfileViewModel editProfileViewModel;
    private final DashboardViewModel dashboardViewModel;


    public EditColorPresenter(EditProfileViewModel editProfileViewModel, DashboardViewModel dashboardViewModel) {
        this.editProfileViewModel = editProfileViewModel;
        this.dashboardViewModel = dashboardViewModel;

    }

    @Override
    public void prepareSuccessView(EditColorOutputData outputData) {
        editProfileViewModel.getState().setColor(outputData.getColor());
        editProfileViewModel.getState().setColorError("");
        editProfileViewModel.notifyColorChangeUpdate();

        dashboardViewModel.getState().setColor(outputData.getColor());
        dashboardViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String error) {
        editProfileViewModel.getState().setColorError(error);
        editProfileViewModel.notifyColorChangeUpdate();
    }
}
