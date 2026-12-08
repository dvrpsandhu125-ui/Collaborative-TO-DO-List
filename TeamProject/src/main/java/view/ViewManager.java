package view;

import interface_adapters.ViewManagerModel;
import interface_adapters.ViewManagerModelListener;
import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 * The View Manager for the program. It listens for property change events
 * in the ViewManagerModel and updates which View should be visible.
 */
public class ViewManager implements ViewManagerModelListener {
  private final CardLayout cardLayout;
  private final JPanel views;
  private final ViewManagerModel viewManagerModel;

  /**
   * Constructs the view manager and registers it as a view model listener.
   *
   * @param views            the panel containing the application's views
   * @param cardLayout       the layout responsible for switching between views
   * @param viewManagerModel the view model responsible for managing the current view
   */
  public ViewManager(JPanel views, CardLayout cardLayout, ViewManagerModel viewManagerModel) {
    this.views = views;
    this.cardLayout = cardLayout;
    this.viewManagerModel = viewManagerModel;
    this.viewManagerModel.addListener(this);
  }

  @Override
  public void viewChanged() {
    cardLayout.show(views, viewManagerModel.getCurrentViewName());
    UIStyle.applyTo(views);
  }
}