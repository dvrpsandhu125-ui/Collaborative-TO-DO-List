package interface_adapters.manage_dashboard;

public class EditProfileMemento {
    private String username = "";
    private String color = "";


    public EditProfileMemento(EditProfileState state) {
        this.username = state.getName();
        this.color = state.getColor();
    }

    public String getUsername() {
        return username;
    }
    public String getColor() {
        return color;
    }
}
