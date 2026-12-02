package interface_adapters.manage_dashboard;

import java.util.ArrayList;
import java.util.List;

public class DashboardViewModel {

    private final List<DashboardViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "Dashboard View";

    private DashboardState state = new DashboardState();

    public DashboardState getState() {
        return this.state;
    }

    public void setState(DashboardState state) {
        this.state = state;
    }

    public void addListener(DashboardViewModelListener listener) {
        listeners.add(listener);
    }

    public void notifyStateChanged() {
        for (DashboardViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
