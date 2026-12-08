package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_name.EditNameInputBoundary;
import use_case.manage_dashboard.edit_name.EditNameInputData;

/**
 * The controller for the Edit Name use case.
 */
public class EditNameController {
  /**
   * Controller for the Edit Name Use Case.
   */
  private final EditNameInputBoundary editNameUseCaseInteractor;

  /**
   * Creates an EditNameController.
   *
   * @param editNameUseCaseInteractor the interactor that handles the edit name operation
   */
  public EditNameController(EditNameInputBoundary editNameUseCaseInteractor) {
    this.editNameUseCaseInteractor = editNameUseCaseInteractor;

  }

  /**
   * Executes the Edit Name Use Case.
   *
   * @param userId          the user ID whose username to change
   * @param currentUsername the user whose username to change
   * @param newUsername     the user's color
   */
  public void execute(String userId, String currentUsername, String newUsername) {
    final EditNameInputData editNameInputData =
            new EditNameInputData(userId, currentUsername, newUsername);

    editNameUseCaseInteractor.execute(editNameInputData);

  }
}

