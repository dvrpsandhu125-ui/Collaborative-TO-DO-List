package interface_adapters.create_edit_group;

import java.util.ArrayList;
import java.util.List;

public class GroupViewModel {
    private GroupState state = new GroupState();
    private final List<GroupViewModelListener> listeners = new ArrayList<>();

    public GroupState getState() { return state; }
    public void setState(GroupState state) { this.state = state; }   // does not notify

    public void addListener(GroupViewModelListener l) { listeners.add(l); }

    /** Presenters call this after updating the state. */
    public void fireStateChanged() {
        for (GroupViewModelListener l : listeners) {
            l.stateChanged();
        }
    }
}