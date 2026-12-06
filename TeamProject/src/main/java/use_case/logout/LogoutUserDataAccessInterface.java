package use_case.logout;

import entity.User;

/**
 * DAO interface for the Logout Use Case.
 */
public interface LogoutUserDataAccessInterface {

    /**
     * Returns the username of the current user of the application.
     * @return the username of the current user
     */
    String getCurrentUserId();

    /**
     * Sets the user Id indicating who is the current user of the application.
     * @param userId the current user
     */
    void setCurrentUserId(String userId);

    User get(String userId);
}
