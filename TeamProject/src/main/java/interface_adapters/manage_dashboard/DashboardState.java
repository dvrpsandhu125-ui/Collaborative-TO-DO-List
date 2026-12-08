package interface_adapters.manage_dashboard;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Stores the state of the Dashboard view.
 */
public class DashboardState {

  private String username = "";
  private String color = "";
  private Map<String, String> groups = new LinkedHashMap<>();

  /**
   * Sets the username displayed on the dashboard.
   *
   * @param username the username to set
   */
  // Setters and getters for username and groups
  public void setUsername(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public String getColor() {
    return color;
  }

  public void setGroups(Map<String, String> groups) {
    this.groups = groups;
  }

  public Map<String, String> getGroups() {
    return groups;
  }
}
