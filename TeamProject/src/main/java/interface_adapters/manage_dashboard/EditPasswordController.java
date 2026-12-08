package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_password.EditPasswordInputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordInputData;

/**
 * The controller for the Edit Password use case.
 */
public class EditPasswordController {
  /**
   * Controller for the Edit Password Use Case.
   */
  private final EditPasswordInputBoundary editPasswordUseCaseInteractor;

  /**
   * Creates an EditPasswordController.
   *
   * @param editPasswordUseCaseInteractor the interactor that handles the edit password operation
   */
  public EditPasswordController(EditPasswordInputBoundary editPasswordUseCaseInteractor) {
    this.editPasswordUseCaseInteractor = editPasswordUseCaseInteractor;
  }

  /**
   * Executes the Edit Password Use Case.
   *
   * @param userId   the user ID whose password to change
   * @param password the user's password
   */
  public void execute(String userId, String password) {
    final EditPasswordInputData editPasswordInputData = new EditPasswordInputData(userId, password);

    editPasswordUseCaseInteractor.execute(editPasswordInputData);

  }
}
