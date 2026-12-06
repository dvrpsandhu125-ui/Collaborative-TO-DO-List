package interface_adapters.creating_editing_task;

import interface_adapters.memento.MementoHistory;

import java.util.ArrayList;
import java.util.List;

public class EditTaskViewModel {

    private final List<EditTaskViewModelListener> listeners = new ArrayList<>();

    private static final String VIEW_MODEL_NAME = " edit task";

    private EditTaskState state = new EditTaskState();

    private final MementoHistory<EditTaskMemento> history = new MementoHistory<>();

    public EditTaskState getState() {
        return state;
    }

    public void setState(EditTaskState state) { this.state = state; }

    public void addListener(EditTaskViewModelListener listener) {
        listeners.add(listener);
    }

    public void notifyStateChanged() {
        for (EditTaskViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

    public void saveHistory() {
        history.save(getState().createMemento());
    }

    public void undo() {
        if (history.canUndo()) {
            EditTaskMemento memento = history.undo();
            getState().restoreMemento(memento);
            notifyStateChanged();
        }
    }

    public void clearHistory() {
        history.clear();
    }
}
