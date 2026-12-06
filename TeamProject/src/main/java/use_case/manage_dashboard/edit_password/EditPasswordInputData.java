package use_case.manage_dashboard.edit_password;

/**
 * The Input Data for the Edit Password Use Case.
 */

public class EditPasswordInputData {

    private final String userId;
    private final String password;


    public EditPasswordInputData(String userId, String password) {
        this.userId = userId;
        this.password = password;
    }

    String getUserId() { return userId; }

    String getPassword() {
        return password;
    }

}
