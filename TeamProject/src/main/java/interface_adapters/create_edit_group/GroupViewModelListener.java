package interface_adapters.create_edit_group;

/**
 * Defines the listener interface for group view model state changes.
 */
public interface GroupViewModelListener {
  /**
   * Responds to changes in the group state.
   */
  void stateChanged();

  /**
   * Responds to state changes resulting from an undo operation.
   *
   * <p>The default implementation performs no action.
   */
  default void undoStateChanged() {
  }
}