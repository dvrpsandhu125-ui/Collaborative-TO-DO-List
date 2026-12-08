package interface_adapters.creating_editing_task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores a snapshot of the edit task state.
 *
 * <p>Supports the Memento design pattern by preserving task information
 * so that previous unsaved changes can be restored.
 */
public class EditTaskMemento {

  private final String taskName;
  private final String description;
  private final String status;
  private final LocalDate deadline;
  private final String location;
  private final List<String> assignedMembers;

  /**
   * Constructs a memento containing a snapshot of the current edit task state.
   *
   * @param state the edit task state to preserve
   */
  public EditTaskMemento(EditTaskState state) {
    this.taskName = state.getTaskName();
    this.description = state.getDescription();
    this.status = state.getStatus();
    this.deadline = state.getDeadline();
    this.location = state.getLocation();
    this.assignedMembers = new ArrayList<>(
        state.getAssignedMembers()
    );
  }

  public String getTaskName() {
    return taskName;
  }

  public String getDescription() {
    return description;
  }

  public String getStatus() {
    return status;
  }

  public LocalDate getDeadline() {
    return deadline;
  }

  public String getLocation() {
    return location;
  }

  public List<String> getAssignedMembers() {
    return new ArrayList<>(assignedMembers);
  }
}