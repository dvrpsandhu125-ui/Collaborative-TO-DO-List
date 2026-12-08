package interface_adapters.creating_editing_task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the current state of the create task view.
 *
 * <p>Stores task information entered by the user, available group members,
 * assigned members, and validation error messages.
 */

public class CreateTaskState {

  private String groupId;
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

  public List<String> getAvailableMembers() {
    return availableMembers;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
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

  public void setAvailableMembers(List<String> availableMembers) {
    this.availableMembers = availableMembers;
  }

  public void setAssignedMembers(List<String> assignedMembers) {
    this.assignedMembers = assignedMembers;
  }

  public void setError(String error) {
    this.error = error;
  }
}