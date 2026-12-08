package interface_adapters.logout;

import interface_adapters.ViewManagerModel;
import interface_adapters.logged_in.LoggedInState;
import interface_adapters.logged_in.LoggedInViewModel;
import interface_adapters.login.LoginState;
import interface_adapters.login.LoginViewModel;
import use_case.logout.LogoutOutputBoundary;
import use_case.logout.LogoutOutputData;

/**
 * The Presenter for the Logout Use Case.
 */
public class LogoutPresenter implements LogoutOutputBoundary {

  private final LoggedInViewModel loggedInViewModel;
  private final ViewManagerModel viewManagerModel;
  private final LoginViewModel loginViewModel;

  /**
   * Creates a LogoutPresenter.
   *
   * @param viewManagerModel manages navigation between views
   * @param loggedInViewModel stores the state of the logged-in view
   * @param loginViewModel stores the state of the login view
   */
  public LogoutPresenter(ViewManagerModel viewManagerModel,
                         LoggedInViewModel loggedInViewModel,
                         LoginViewModel loginViewModel) {
    this.viewManagerModel = viewManagerModel;
    this.loggedInViewModel = loggedInViewModel;
    this.loginViewModel = loginViewModel;
  }

  @Override
  public void prepareSuccessView(LogoutOutputData response) {
    // We need to switch to the login view, which should have
    // an empty username and password.

    // We also need to set the username in the LoggedInState to
    // the empty string.

    LoggedInState loggedInState = loggedInViewModel.getState();
    loggedInState.setUsername("");
    loggedInState.setPassword("");
    loggedInViewModel.setState(loggedInState);
    loggedInViewModel.notifyStateChanged();
    // 1. get the LoggedInState out of the appropriate View Model,
    // 2. set the username in the state to the empty string
    // 3. notify so that the View that is listening is updated.

    LoginState loginState = loginViewModel.getState();
    loginState.setUsername(response.getUsername());
    loginState.setPassword("");
    loginState.setLoginError(null);
    loginViewModel.setState(loginState);
    loginViewModel.notifyStateChanged();

    // 1. get the LoginState out of the appropriate View Model,
    // 2. set the username in the state to be the username of the user that just logged out,
    // 3. notify so that the View that is listening is updated.

    // This code tells the View Manager to switch to the LoginView.
    this.viewManagerModel.setState(LoginViewModel.VIEW_NAME);
    this.viewManagerModel.notifyViewChanged();
  }
}
