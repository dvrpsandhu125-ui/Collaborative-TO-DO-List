package interface_adapters.manage_dashboard;

import interface_adapters.memento.MementoHistory;

import java.util.ArrayList;
import java.util.List;

public class EditProfileViewModel {

    private final List<EditProfileViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "editing profile";

    private EditProfileState state = new EditProfileState();


    private final MementoHistory<EditProfileMemento> history = new MementoHistory<>();

    public EditProfileState getState() {
        return this.state;
    }

    public void setState(EditProfileState state) {
        this.state = state;
    }

    public void addListener(EditProfileViewModelListener listener) {
        listeners.add(listener);
    }

    public void notifyStateChanged() {
        for (EditProfileViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

    public void notifyUsernameChangeUpdate() {
        for (EditProfileViewModelListener listener : listeners) {
            listener.usernameChanged();
        }
    }

    public void notifyPasswordChangeUpdate() {
        for (EditProfileViewModelListener listener : listeners) {
            listener.passwordChanged();
        }
    }

    public void notifyColorChangeUpdate() {
        for (EditProfileViewModelListener listener : listeners) {
            listener.colorChanged();
        }
    }

    public void saveHistory() {
        history.save(state.createMemento());
    }

    public void undo() {
        if (history.canUndo()) {
            EditProfileMemento memento = history.undo();

            state.restoreMemento(memento);
            notifyUndoStateChanged();
        }
    }

    public void clearHistory() {
        history.clear();
    }

    public void notifyUndoStateChanged() {
        for (EditProfileViewModelListener listener : listeners) {
            listener.undoStateChanged();
        }
    }
}
