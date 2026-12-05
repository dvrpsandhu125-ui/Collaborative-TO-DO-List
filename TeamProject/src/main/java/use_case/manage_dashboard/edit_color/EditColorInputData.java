package use_case.manage_dashboard.edit_color;

/**
 * The Input Data for the Edit Color Use Case.
 */

public class EditColorInputData {

    private final String username;
    private final String color;
    private final String password;


    public EditColorInputData(String username, String password, String color) {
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
