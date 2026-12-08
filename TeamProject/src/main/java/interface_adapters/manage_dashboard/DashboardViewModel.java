package interface_adapters.manage_dashboard;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Dashboard view.
 * Stores dashboard state and notifies listeners when the state changes.
 */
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

  /**
   * Adds a listener to be notified when the dashboard state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(DashboardViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the dashboard state has changed.
   */
  public void notifyStateChanged() {
    for (DashboardViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}
