package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_color.EditColorInputBoundary;
import use_case.manage_dashboard.edit_color.EditColorInputData;

public class EditColorController {
    /**
     * Controller for the Edit Color Use Case.
     */
    private final EditColorInputBoundary editColorUseCaseInteractor;

    public EditColorController(EditColorInputBoundary editColorUseCaseInteractor) {
        this.editColorUseCaseInteractor = editColorUseCaseInteractor;
    }

    /**
     * Executes the Edit Color Use Case.
     *
     * @param userId the user ID whose color to change
     * @param username the user whose color to change
     * @param color the user's new color
     */
    public void execute(String userId, String username, String password, String color) {
        final EditColorInputData editColorInputData = new EditColorInputData(userId, username, password, color);

        editColorUseCaseInteractor.execute(editColorInputData);

    }
}

