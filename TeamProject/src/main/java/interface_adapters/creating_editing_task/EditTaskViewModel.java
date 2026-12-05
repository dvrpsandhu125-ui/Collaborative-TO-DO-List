package interface_adapters.creating_editing_task;

import java.util.ArrayList;
import java.util.List;

public class EditTaskViewModel {

    private final List<EditTaskViewModelListener> listeners = new ArrayList<>();

    private static final String VIEW_MODEL_NAME = " edit task";

    private EditTaskState state = new EditTaskState();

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
}
