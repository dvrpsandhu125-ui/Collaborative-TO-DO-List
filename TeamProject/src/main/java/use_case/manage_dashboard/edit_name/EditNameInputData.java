package use_case.manage_dashboard.edit_name;

/**
 * The Input Data for the Edit Name Use Case.
 */

public class EditNameInputData {

    private final String userId;
    private final String currentName;
    private final String newName;


    public EditNameInputData(String userId, String currentName, String newName) {
        this.userId = userId;
        this.currentName = currentName;
        this.newName = newName;
    }

    String getUserId() { return userId; }

    String getCurrentName() { return currentName; }

    String getNewName() { return newName; }

}
