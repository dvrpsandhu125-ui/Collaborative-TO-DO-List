package interface_adapters.manage_dashboard;

import use_case.manage_dashboard.edit_color.EditColorInputBoundary;
import use_case.manage_dashboard.edit_color.EditColorInputData;

/**
 * The controller for the Edit Color use case.
 */
public class EditColorController {
  /**
   * Controller for the Edit Color Use Case.
   */
  private final EditColorInputBoundary editColorUseCaseInteractor;

  /**
   * Creates an EditColorController.
   *
   * @param editColorUseCaseInteractor the interactor that handles the edit color operation
   */
  public EditColorController(EditColorInputBoundary editColorUseCaseInteractor) {
    this.editColorUseCaseInteractor = editColorUseCaseInteractor;
  }

  /**
   * Executes the Edit Color Use Case.
   *
   * @param userId   the user ID whose color to change
   * @param color    the user's new color
   */
  public void execute(String userId, String color) {
    final EditColorInputData editColorInputData = new EditColorInputData(userId, color);

    editColorUseCaseInteractor.execute(editColorInputData);

  }
}

