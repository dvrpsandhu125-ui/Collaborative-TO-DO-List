package interface_adapters.manage_dashboard;

public class EditProfileState {

    private String username = "";
    private String password = "";
    private String color = "";

    private String usernameError = "";
    private String passwordError = "";
    private String colorError = "";

    private String draftName = "";
    private String draftColor = "";

    public EditProfileState(EditProfileState copy) {
        username = copy.username;
        password = copy.password;
        color = copy.color;

        usernameError = copy.usernameError;
        passwordError = copy.passwordError;
        colorError = copy.colorError;
    }

    public EditProfileState() {}


    // Name, Password, Color
    public void setName(String name) {
        this.username = name;
    }

    public String getName() {
        return username;
    }

    public void setPassword (String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }


    // Error messages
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
