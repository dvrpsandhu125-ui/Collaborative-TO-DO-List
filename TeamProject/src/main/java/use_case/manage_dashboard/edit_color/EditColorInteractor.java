package use_case.manage_dashboard.edit_color;

import entity.User;
import entity.UserFactory;

/**
 * The Edit Color Interactor.
 */

public class EditColorInteractor implements EditColorInputBoundary {
  private final EditColorUserDataAccessInterface userDataAccessObject;
  private final EditColorOutputBoundary userPresenter;
  private final UserFactory userFactory;

  /**
   * Creates an EditColorInteractor.
   *
   * @param editColorUserDataAccessInterface provides access to user data
   * @param userPresenter presents the result of the edit color operation
   * @param userFactory creates updated User objects
   */

  public EditColorInteractor(EditColorUserDataAccessInterface editColorUserDataAccessInterface,
                             EditColorOutputBoundary userPresenter,
                             UserFactory userFactory) {
    this.userDataAccessObject = editColorUserDataAccessInterface;
    this.userPresenter = userPresenter;
    this.userFactory = userFactory;
  }

  @Override
  public void execute(EditColorInputData editColorInputData) {
    if ("".equals(editColorInputData.getColor())) {
      userPresenter.prepareFailView("No color was ever selected.");
    } else {
      System.out.println("User ID passed to EditColorInteractor: ["
              + editColorInputData.getUserId() + "]");

      final User existing = userDataAccessObject.get(editColorInputData.getUserId());

      System.out.println("Was user found? " + (existing != null));

      final User updated = userFactory.create(
              existing.getUserId(),
              existing.getName(),
              existing.getPassword(),
              editColorInputData.getColor());

      userDataAccessObject.updateColor(updated);

      final EditColorOutputData editColorOutputData = new EditColorOutputData(updated.getColor());
      userPresenter.prepareSuccessView(editColorOutputData);

    }
  }
}
