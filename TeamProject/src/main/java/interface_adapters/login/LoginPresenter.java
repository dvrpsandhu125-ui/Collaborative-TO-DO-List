package interface_adapters.login;

import interface_adapters.ViewManagerModel;
import interface_adapters.logged_in.LoggedInState;
import interface_adapters.logged_in.LoggedInViewModel;
import interface_adapters.manage_dashboard.DashboardViewModel;
import interface_adapters.manage_dashboard.EditProfileViewModel;
import interface_adapters.manage_dashboard.DashboardViewModel;
import interface_adapters.manage_dashboard.DashboardState;
import data_access.FileUserDataAccessObject;
import data_access.GroupDataAccessInterface;
import interface_adapters.manage_dashboard.EditProfileState;
import interface_adapters.manage_dashboard.EditProfileViewModel;
import use_case.login.LoginOutputBoundary;
import use_case.login.LoginOutputData;

import entity.User;

import java.util.Map;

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
        this.editProfileViewModel= editProfileViewModel;
        this.userDataAccessObject= userDataAccessObject;
        this.dashboardViewModel= dashboardViewModel;
        this.groupDataAccessObject= groupDataAccessObject;
    }

    @Override
    public void prepareSuccessView(LoginOutputData response) {
        // On success, update the loggedInViewModel's state
        final LoggedInState loggedInState = loggedInViewModel.getState();
        loggedInState.setUsername(response.getUsername());
        DashboardState dashboardState = dashboardViewModel.getState();
        dashboardState.setUsername(response.getUsername());

        Map<String, String> userGroups =
                groupDataAccessObject.getGroupsForUser(response.getUsername());

        dashboardState.setGroups(userGroups);
        dashboardViewModel.notifyStateChanged();
        final User user = userDataAccessObject.get(response.getUsername());
        editProfileViewModel.getState().setName(user.getName());
        editProfileViewModel.getState().setColor(user.getColor());
        editProfileViewModel.getState().setPassword(user.getPassword());
        this.loggedInViewModel.notifyStateChanged();

        final EditProfileState editState = editProfileViewModel.getState();
        editState.setUserId(response.getUserId());
        editState.setName(response.getUsername());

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