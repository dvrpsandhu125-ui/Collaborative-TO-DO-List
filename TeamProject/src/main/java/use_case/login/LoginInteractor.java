package use_case.login;

import entity.User;

/**
 * The Login Interactor.
 */
public class LoginInteractor implements LoginInputBoundary {
  private final LoginUserDataAccessInterface userDataAccessObject;
  private final LoginOutputBoundary loginPresenter;

  /**
   * Creates a LoginInteractor.
   *
   * @param userDataAccessInterface provides access to user account data
   * @param loginOutputBoundary presents the result of the login operation
   */

  public LoginInteractor(LoginUserDataAccessInterface userDataAccessInterface,
                         LoginOutputBoundary loginOutputBoundary) {
    this.userDataAccessObject = userDataAccessInterface;
    this.loginPresenter = loginOutputBoundary;
  }

  /**
   * Validates the user's credentials and processes the login request.
   *
   * @param loginInputData the information required to log in
   */

  @Override
  public void execute(LoginInputData loginInputData) {
    final String username = loginInputData.getUsername();
    final String password = loginInputData.getPassword();
    if (!userDataAccessObject.existsByName(username)) {
      loginPresenter.prepareFailView(username + ": Account does not exist.");
    } else {
      final User user = userDataAccessObject.getByUsername(username);
      if (!password.equals(user.getPassword())) {
        loginPresenter.prepareFailView("Incorrect password for \"" + username + "\".");
      } else {
        userDataAccessObject.setCurrentUserId(user.getUserId());

        final LoginOutputData loginOutputData = new LoginOutputData(
                user.getUserId(), user.getName());
        loginPresenter.prepareSuccessView(loginOutputData);
      }
    }
  }
}