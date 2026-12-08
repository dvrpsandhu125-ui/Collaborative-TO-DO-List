package interface_adapters;

/**
 * Listens for changes to the View Manager Model.
 */
public interface ViewManagerModelListener {

  /**
   * Update which view is currently being displayed.
   */
  void viewChanged();
}