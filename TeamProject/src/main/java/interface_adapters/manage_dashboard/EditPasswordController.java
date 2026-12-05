package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_password.EditPasswordInputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordInputData;

public class EditPasswordController {
    /**
     * Controller for the Edit Password Use Case.
     */
    private final EditPasswordInputBoundary editPasswordUseCaseInteractor;

    public EditPasswordController(EditPasswordInputBoundary editPasswordUseCaseInteractor) {
        this.editPasswordUseCaseInteractor = editPasswordUseCaseInteractor;
    }

    /**
     * Executes the Edit Password Use Case.
     *
     * @param userId the user ID whose password to change
     * @param username the user whose password to change
     * @param password the user's password
     * @param color the user's color
     */
    public void execute(String userId, String username, String password, String color) {
        final EditPasswordInputData editPasswordInputData = new EditPasswordInputData(userId, username, password, color);

        editPasswordUseCaseInteractor.execute(editPasswordInputData);

    }
}
