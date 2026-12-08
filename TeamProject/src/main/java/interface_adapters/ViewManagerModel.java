package interface_adapters;

import java.util.ArrayList;
import java.util.List;

/**
 * Model for the View Manager. Its state is the name of the View which
 * is currently active. An initial state of "" is used.
 */
public class ViewManagerModel {

  private final List<ViewManagerModelListener> listeners = new ArrayList<>();

  private String currentViewName = "";

  /**
   * Returns the name of the currently active view.
   *
   * @return the current view name
   */

  public String getCurrentViewName() {
    return this.currentViewName;
  }

  public void setState(String currentViewName) {
    this.currentViewName = currentViewName;
  }

  /**
   * Adds a listener to be notified when the active view changes.
   *
   * @param listener the listener to add
   */
  public void addListener(ViewManagerModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all listeners that the active view has changed.
   */
  public void notifyViewChanged() {
    for (ViewManagerModelListener listener : listeners) {
      listener.viewChanged();
    }
  }

}
