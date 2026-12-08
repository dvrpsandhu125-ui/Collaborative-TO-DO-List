package interface_adapters.creating_editing_task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the current state of the edit task view.
 *
 * <p>Stores task information, available group members, assigned members,
 * and validation errors. Supports saving and restoring previous states
 * through the Memento design pattern.
 */
public class EditTaskState {

  private String groupId;
  private int taskId;
  private String taskName = "";
  private String description = "";
  private String status = "";
  private LocalDate deadline = null;
  private String location = "";
  private List<String> availableMembers = new ArrayList<>();
  private List<String> assignedMembers = new ArrayList<>();
  private String error;

  public String getGroupId() {
    return groupId;
  }

  public int getTaskId() {
    return taskId;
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
    return assignedMembers;
  }

  public String getError() {
    return error;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
  }

  public void setTaskId(int taskId) {
    this.taskId = taskId;
  }

  public void setTaskName(String taskName) {
    this.taskName = taskName;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setDeadline(LocalDate deadline) {
    this.deadline = deadline;
  }

  public void setLocation(String location) {
    this.location = location;
  }

  public void setAssignedMembers(List<String> assignedMembers) {
    this.assignedMembers = assignedMembers;
  }

  public void setError(String error) {
    this.error = error;
  }

  /**
   * Creates a memento containing a snapshot of the current editable task information.
   *
   * @return a memento representing the current editable task information
   */
  public EditTaskMemento createMemento() {
    return new EditTaskMemento(this);
  }

  /**
   * Restores editable task information from a previously saved memento.
   *
   * @param memento the memento containing the previous editable task information
   */
  public void restoreMemento(EditTaskMemento memento) {
    this.taskName = memento.getTaskName();
    this.description = memento.getDescription();
    this.status = memento.getStatus();
    this.deadline = memento.getDeadline();
    this.location = memento.getLocation();
    this.assignedMembers = memento.getAssignedMembers();
  }

  public List<String> getAvailableMembers() {
    return availableMembers;
  }

  public void setAvailableMembers(List<String> availableMembers) {
    this.availableMembers = availableMembers;
  }
}