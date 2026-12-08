package interface_adapters.create_edit_group;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a snapshot of the draft group names.
 *
 * <p>Supports the Memento design pattern by preserving unsaved group name
 * changes for the undo operation.
 */
public class GroupMemento {

  private final Map<String, String> draftGroupNames;

  /**
   * Creates a memento containing a snapshot of the current draft group names.
   *
   * @param state the group state to capture
   */
  public GroupMemento(GroupState state) {
    this.draftGroupNames =
        new LinkedHashMap<>(state.getDraftGroupNames());
  }

  public Map<String, String> getDraftGroupNames() {
    return new LinkedHashMap<>(draftGroupNames);
  }
}