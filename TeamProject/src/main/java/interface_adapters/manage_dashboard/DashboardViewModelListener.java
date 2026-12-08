package interface_adapters.manage_dashboard;

/**
 * Listens for changes to the Dashboard View Model.
 */
public interface DashboardViewModelListener {

  /**
   * The edit profile state was updated.
   */
  void stateChanged();

}
