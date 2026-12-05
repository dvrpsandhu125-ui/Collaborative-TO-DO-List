package use_case.manage_dashboard.edit_name;

/**
 * The Input Data for the Edit Name Use Case.
 */

public class EditNameInputData {

    private final String userId;
    private final String currentName;
    private final String newName;
    private final String password;
    private final String color;


    public EditNameInputData(String userId, String currentName, String newName, String password, String color) {
        this.userId = userId;
        this.currentName = currentName;
        this.newName = newName;
        this.password = password;
        this.color = color;
    }

    String getUserId() { return userId; }

    String getCurrentName() { return currentName; }

    String getNewName() { return newName; }

    String getPassword() { return password; }

    String getColor() { return color; }
}
