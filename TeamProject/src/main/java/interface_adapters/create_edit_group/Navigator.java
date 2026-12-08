package interface_adapters.create_edit_group;

/**
 * Defines the navigation behavior for switching between application views.
 */
public interface Navigator {
  /**
   * Navigates to the specified view.
   *
   * @param viewName the name of the destination view
   */
  void navigateTo(String viewName);
}