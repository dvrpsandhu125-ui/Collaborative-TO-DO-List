package use_case.logout;

/**
 * The Logout Interactor.
 */
public class LogoutInteractor implements LogoutInputBoundary {
  private LogoutUserDataAccessInterface userDataAccessObject;
  private LogoutOutputBoundary logoutPresenter;

  /**
   * Creates a LogoutInteractor.
   *
   * @param userDataAccessInterface provides access to user account data
   * @param logoutOutputBoundary presents the result of the logout operation
   */
  public LogoutInteractor(LogoutUserDataAccessInterface userDataAccessInterface,
                          LogoutOutputBoundary logoutOutputBoundary) {
    this.userDataAccessObject = userDataAccessInterface;
    this.logoutPresenter = logoutOutputBoundary;
  }

  @Override
  public void execute() {
    String userId = userDataAccessObject.getCurrentUserId();
    String username = userDataAccessObject.get(userId).getName();

    userDataAccessObject.setCurrentUserId(null);
    LogoutOutputData outputData = new LogoutOutputData(username);
    logoutPresenter.prepareSuccessView(outputData);
    // * set the current username to null in the DAO
    // * instantiate the `LogoutOutputData`, which needs to contain the username.
    // * tell the presenter to prepare a success view.
  }
}