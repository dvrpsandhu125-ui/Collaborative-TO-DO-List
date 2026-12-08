package interface_adapters.create_edit_group;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the current state of the group management view.
 *
 * <p>Stores group information, membership details, error messages,
 * and unsaved group name changes.
 *
 * <p>Supports the Memento design pattern for restoring draft group names.
 */
public class GroupState {
  private String username = "";                 // logged-in user
  private String groupId = "";                  // group being invited to
  private String groupName = "";
  private final List<String> members = new ArrayList<>();
  private final Map<String, String> groups = new LinkedHashMap<>(); // id -> name
  private String error = "";
  private Map<String, String> draftGroupNames = new LinkedHashMap<>();

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getGroupId() {
    return groupId;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
  }

  public String getGroupName() {
    return groupName;
  }

  public void setGroupName(String groupName) {
    this.groupName = groupName;
  }

  public List<String> getMembers() {
    return members;
  }

  public Map<String, String> getGroups() {
    return groups;
  }

  public String getError() {
    return error;
  }

  public void setError(String error) {
    this.error = error == null ? "" : error;
  }

  public Map<String, String> getDraftGroupNames() {
    return draftGroupNames;
  }

  public void setDraftGroupNames(Map<String, String> draftGroupNames) {
    this.draftGroupNames = new LinkedHashMap<>(draftGroupNames);
  }

  /**
   * Creates a snapshot of the current draft group names.
   *
   * @return a memento containing the current draft group names
   */
  public GroupMemento createMemento() {
    return new GroupMemento(this);
  }

  /**
   * Restores the draft group names from a previously saved memento.
   *
   * @param memento the memento containing the previous draft group names
   */
  public void restoreMemento(GroupMemento memento) {
    this.draftGroupNames = memento.getDraftGroupNames();
  }
}