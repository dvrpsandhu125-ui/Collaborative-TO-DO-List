package interface_adapters.signup;

import interface_adapters.ViewManagerModel;
import interface_adapters.login.LoginState;
import interface_adapters.login.LoginViewModel;
import use_case.signup.SignupOutputBoundary;
import use_case.signup.SignupOutputData;

/**
 * The Presenter for the Signup Use Case.
 */
public class SignupPresenter implements SignupOutputBoundary {

  private final SignupViewModel signupViewModel;
  private final LoginViewModel loginViewModel;
  private final ViewManagerModel viewManagerModel;

  /**
   * Creates a SignupPresenter.
   *
   * @param viewManagerModel manages navigation between views
   * @param signupViewModel stores the state of the signup view
   * @param loginViewModel stores the state of the login view
   */
  public SignupPresenter(ViewManagerModel viewManagerModel,
                         SignupViewModel signupViewModel,
                         LoginViewModel loginViewModel) {
    this.viewManagerModel = viewManagerModel;
    this.signupViewModel = signupViewModel;
    this.loginViewModel = loginViewModel;
  }

  @Override
  public void prepareSuccessView(SignupOutputData response) {
    // On success, switch to the login view.
    final LoginState loginState = loginViewModel.getState();
    loginState.setUsername(response.getUsername());
    loginViewModel.notifyStateChanged();

    viewManagerModel.setState(LoginViewModel.VIEW_NAME);
    viewManagerModel.notifyViewChanged();
  }

  @Override
  public void prepareFailView(String error) {
    final SignupState signupState = signupViewModel.getState();
    signupState.setUsernameError(error);
    signupViewModel.notifyStateChanged();
  }

  @Override
  public void switchToLoginView() {
    viewManagerModel.setState(LoginViewModel.VIEW_NAME);
    viewManagerModel.notifyViewChanged();
  }
}