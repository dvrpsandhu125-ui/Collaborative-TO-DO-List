package use_case.manage_dashboard.edit_name;

/**
 * The Input Data for the Edit Name Use Case.
 */

public class EditNameInputData {

    private final String currentName;
    private final String newName;


    public EditNameInputData(String currentName, String newName){
        this.currentName = currentName;
        this.newName = newName;
    }

    String getCurrentName() { return currentName; }
    String getNewName() { return newName; }

}
