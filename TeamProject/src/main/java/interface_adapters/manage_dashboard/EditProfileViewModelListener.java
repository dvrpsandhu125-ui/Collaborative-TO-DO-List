package interface_adapters.manage_dashboard;

public interface EditProfileViewModelListener {

    /**
     * The edit profile state was updated.
     */
    void stateChanged();

    /**
     * A username change attempt occurred.
     */
    void usernameChanged();

    /**
     * A password change attempt occurred.
     */
    void passwordChanged();

    /**
     * A color change attempt occurred.
     */
    void colorChanged();

    void undoStateChanged();

}
