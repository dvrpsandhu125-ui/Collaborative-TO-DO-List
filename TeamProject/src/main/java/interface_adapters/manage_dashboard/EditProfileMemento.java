package interface_adapters.manage_dashboard;

public class EditProfileMemento {
    private String username = "";
    private String color = "";


    public EditProfileMemento(EditProfileState state) {
        this.username = state.getDraftName();
        this.color = state.getDraftColor();
    }

    public String getUsername() {
        return username;
    }
    public String getColor() {
        return color;
    }

}
