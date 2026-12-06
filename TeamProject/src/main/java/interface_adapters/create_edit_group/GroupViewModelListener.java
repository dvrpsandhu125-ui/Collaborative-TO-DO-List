package interface_adapters.create_edit_group;

public interface GroupViewModelListener {
    void stateChanged();
    default undoStateChanged();

    void undoStateChanged();
}