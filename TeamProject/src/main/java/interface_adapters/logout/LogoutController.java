package interface_adapters.logout;

import use_case.logout.LogoutInputBoundary;

/**
 * The controller for the Logout Use Case.
 */
public class LogoutController {

  private final LogoutInputBoundary logoutUseCaseInteractor;

  /**
   * Creates a LogoutController.
   *
   * @param logoutUseCaseInteractor the interactor that handles the logout operation
   */
  public LogoutController(LogoutInputBoundary logoutUseCaseInteractor) {
    this.logoutUseCaseInteractor = logoutUseCaseInteractor;
  }

  /**
   * Executes the Logout Use Case.
   */
  public void execute() {
    logoutUseCaseInteractor.execute();
  }
}