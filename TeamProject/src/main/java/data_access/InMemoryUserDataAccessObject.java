package data_access;

import entity.User;
import use_case.change_password.ChangePasswordUserDataAccessInterface;
import use_case.login.LoginUserDataAccessInterface;
import use_case.logout.LogoutUserDataAccessInterface;
import use_case.manage_dashboard.edit_color.EditColorUserDataAccessInterface;
import use_case.manage_dashboard.edit_name.EditNameUserDataAccessInterface;
import use_case.manage_dashboard.edit_password.EditPasswordUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

/**
 * In-memory implementation of the DAO for storing user data. This implementation does
 * NOT persist data between runs of the program.
 */
public class InMemoryUserDataAccessObject implements
        SignupUserDataAccessInterface,
        LoginUserDataAccessInterface,
        ChangePasswordUserDataAccessInterface,
        LogoutUserDataAccessInterface,
        EditColorUserDataAccessInterface,
        EditPasswordUserDataAccessInterface,
        EditNameUserDataAccessInterface {

    private final Map<String, User> users = new HashMap<>();

    private String currentUserId;


    @Override
    public void save(User user) {
        users.put(user.getUserId(), user);
    }

    @Override
    public User get(String userId) {
        return users.get(userId);
    }

    @Override
    public User getByUsername(String username) {
        for (User user: users.values()) {
            if (user.getName().equals(username)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public void setCurrentUserId(String userId) {
        this.currentUserId = userId;

    }

    @Override
    public String getCurrentUserId() {
        return currentUserId;
    }

    /*
    @Override
    public void setCurrentUsername(String name) {
        currentUsername = name;
    }

    @Override
    public String getCurrentUsername() {
        return currentUsername;
    }

    @Override
    public void changePassword(User user) {
        // Replace the old entry with the new password
        users.put(user.getName(), user);
    }

     */

    @Override
    public void updateColor(User user) {
        users.put(user.getColor(), user);
    }

    @Override
    public void updatePassword(User user) {
        users.put(user.getUserId(), user);
    }


    @Override
    public void update(User user) {
        users.put(user.getUserId(), user);
    }

    @Override
    public void changePassword(User user) {
        users.put(user.getUserId(), user);
    }

    @Override
    public boolean existsByName(String identifier) {
        return getByUsername(identifier) != null;
    }

    @Override
    public boolean usernameTaken(String username){
        return existsByName(username);
    }
}