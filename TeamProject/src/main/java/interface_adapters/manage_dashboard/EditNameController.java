package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_name.EditNameInputBoundary;
import use_case.manage_dashboard.edit_name.EditNameInputData;

public class EditNameController {
    /**
     * Controller for the Edit Name Use Case.
     */
    private final EditNameInputBoundary editNameUseCaseInteractor;

    public EditNameController(EditNameInputBoundary editNameUseCaseInteractor) {
        this.editNameUseCaseInteractor = editNameUseCaseInteractor;
    }

    /**
     * Executes the Edit Name Use Case.
     *
     * @param userId the user ID whose username to change
     * @param currentUsername the user whose username to change
     * @param newUsername the user's color
     */
    public void execute(String userId, String currentUsername, String newUsername, String password, String color) {
        final EditNameInputData editNameInputData = new EditNameInputData(userId, currentUsername, newUsername, password, color);

        editNameUseCaseInteractor.execute(editNameInputData);

    }
}

