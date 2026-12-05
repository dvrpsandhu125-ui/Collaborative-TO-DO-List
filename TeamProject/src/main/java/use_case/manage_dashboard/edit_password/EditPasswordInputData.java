package use_case.manage_dashboard.edit_password;

/**
 * The Input Data for the Edit Password Use Case.
 */

public class EditPasswordInputData {
    private final String username;
    private final String password;
    private final String color;


    public EditPasswordInputData(String username, String password, String color) {
        this.username = username;
        this.password = password;
        this.color = color;
    }

    String getUsername() {
        return username;
    }

    String getPassword() {
        return password;
    }

    String getColor() {
        return color;
    }


}
