package interface_adapters.login;

import data_access.FileUserDataAccessObject;
import entity.User;
import interface_adapters.ViewManagerModel;
import interface_adapters.logged_in.LoggedInState;
import interface_adapters.logged_in.LoggedInViewModel;
import interface_adapters.manage_dashboard.DashboardState;
import interface_adapters.manage_dashboard.DashboardViewModel;
import interface_adapters.manage_dashboard.EditProfileViewModel;
import java.util.Map;
import use_case.create_edit_group.GroupDataAccessInterface;
import use_case.login.LoginOutputBoundary;
import use_case.login.LoginOutputData;

/**
 * The Presenter for the Login Use Case.
 */
public class LoginPresenter implements LoginOutputBoundary {

  private final LoginViewModel loginViewModel;
  private final LoggedInViewModel loggedInViewModel;
  private final ViewManagerModel viewManagerModel;
  private final EditProfileViewModel editProfileViewModel;
  private final FileUserDataAccessObject userDataAccessObject;
  private final DashboardViewModel dashboardViewModel;
  private final GroupDataAccessInterface groupDataAccessObject;

  /**
   * Constructs a presenter for the login use case.
   *
   * @param viewManagerModel the model responsible for view navigation
   * @param loggedInViewModel the view model for the logged-in user
   * @param loginViewModel the view model for the login view
   * @param editProfileViewModel the view model for editing user profiles
   * @param userDataAccessObject the data access object for retrieving users
   * @param dashboardViewModel the view model for the dashboard
   * @param groupDataAccessObject the data access interface for retrieving groups
   */
  public LoginPresenter(ViewManagerModel viewManagerModel,
                        LoggedInViewModel loggedInViewModel,
                        LoginViewModel loginViewModel,
                        EditProfileViewModel editProfileViewModel,
                        FileUserDataAccessObject userDataAccessObject,
                        DashboardViewModel dashboardViewModel,
                        GroupDataAccessInterface groupDataAccessObject) {
    this.viewManagerModel = viewManagerModel;
    this.loggedInViewModel = loggedInViewModel;
    this.loginViewModel = loginViewModel;
    this.editProfileViewModel = editProfileViewModel;
    this.userDataAccessObject = userDataAccessObject;
    this.dashboardViewModel = dashboardViewModel;
    this.groupDataAccessObject = groupDataAccessObject;
  }

  @Override
  public void prepareSuccessView(LoginOutputData response) {
    // On success, update the loggedInViewModel's state
    final LoggedInState loggedInState = loggedInViewModel.getState();
    loggedInState.setUsername(response.getUsername());

    final User user = userDataAccessObject.get(response.getUserId());

    DashboardState dashboardState = dashboardViewModel.getState();
    dashboardState.setUsername(response.getUsername());
    dashboardState.setColor(user.getColor());

    Map<String, String> userGroups =
        groupDataAccessObject.getGroupsForUser(response.getUsername());

    dashboardState.setGroups(userGroups);
    dashboardViewModel.notifyStateChanged();
    editProfileViewModel.getState().setUserId(user.getUserId());
    editProfileViewModel.getState().setName(user.getName());
    editProfileViewModel.getState().setColor(user.getColor());
    this.loggedInViewModel.notifyStateChanged();

    // and clear everything from the LoginViewModel's state
    this.loginViewModel.setState(new LoginState());
    this.loginViewModel.notifyStateChanged();

    // switch to the logged in view
    this.viewManagerModel.setState(DashboardViewModel.VIEW_NAME);
    this.viewManagerModel.notifyViewChanged();
  }

  @Override
  public void prepareFailView(String error) {
    final LoginState loginState = loginViewModel.getState();
    loginState.setLoginError(error);
    loginViewModel.notifyStateChanged();
  }
}