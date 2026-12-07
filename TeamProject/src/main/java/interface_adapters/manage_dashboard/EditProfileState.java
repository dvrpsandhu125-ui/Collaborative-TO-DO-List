package interface_adapters.manage_dashboard;

public class EditProfileState {

    private String userId = "";
    private String username = "";
    private String color = "";

    private String userIdError = "";
    private String usernameError = "";
    private String passwordError = "";
    private String colorError = "";

    private String draftName = "";
    private String draftColor = "";

    public EditProfileState(EditProfileState copy) {
        userId = copy.userId;
        username = copy.username;
        color = copy.color;

        userIdError = copy.userIdError;
        usernameError = copy.usernameError;
        colorError = copy.colorError;

        draftName = copy.draftName;
        draftColor = copy.draftColor;
    }

    public EditProfileState() {}


    // UserId, Name, Password, Color
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserId() { return userId; }

    public void setName(String name) {
        this.username = name;
    }

    public String getName() {
        return username;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }


    // Error messages
    public void setUserIdError(String userIdError) { this.userIdError = userIdError; }

    public String getUserIdError() { return userIdError; }

    public void setNameError(String nameError) {
        this.usernameError = nameError;
    }

    public String getNameError() {
        return usernameError;
    }

    public void setPasswordError(String passwordError) {
        this.passwordError = passwordError;
    }

    public String getPasswordError() {
        return passwordError;
    }

    public void setColorError(String colorError) {
        this.colorError = colorError;
    }

    public String getColorError() {
        return colorError;
    }

    public EditProfileMemento createMemento() {
        return new EditProfileMemento(this);
    }

    public void restoreMemento(EditProfileMemento memento) {
        this.draftName = memento.getUsername();
        this.draftColor = memento.getColor();
    }

    public void setDraftName(String draftName) {
        this.draftName = draftName;
    }
    public String getDraftName() { return draftName; }

    public void setDraftColor(String draftColor) {
        this.draftColor = draftColor;
    }

    public String getDraftColor() { return draftColor; }

}
