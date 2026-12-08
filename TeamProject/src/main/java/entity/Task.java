package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a task associated with a group.
 *
 * <p>A task contains its name, description, status, location, deadline,
 * scheduled date and time, and assigned members.
 *
 * <p>Supports soft deletion and restoration.
 */
public class Task implements Deletable, Restorable {
  private final String groupId;
  private final int taskId;
  private final String taskName;
  private final String taskDescription;
  private final String taskStatus;
  private final String location;
  private final LocalDate deadline;
  private LocalDateTime scheduledDateTime;
  private List<String> assignedMembers;
  private boolean isDeleted;

  /**
   * Constructs a task with the specified task information.
   *
   * @param groupId the identifier of the associated group
   * @param id the unique identifier of the task
   * @param name the name of the task
   * @param description the description of the task
   * @param status the current status of the task
   * @param deadline the deadline of the task
   * @param location the location associated with the task
   * @param assignedMembers the members assigned to the task
   */
  public Task(String groupId, int id, String name, String description, String status,
              LocalDate deadline, String location, List<String> assignedMembers) {
    this.groupId = groupId;
    this.taskId = id;
    this.taskName = name;
    this.taskDescription = description;
    this.taskStatus = status;
    this.location = location;
    this.deadline = deadline;
    this.assignedMembers = assignedMembers;
    this.scheduledDateTime = null;
    this.isDeleted = false;
  }

  /**
   * Constructs a task with default values for optional task information.
   *
   * @param id the unique identifier of the task
   * @param groupId the identifier of the associated group
   * @param name the name of the task
   * @param description the description of the task
   */

  public Task(int id, String groupId, String name, String description) {
    this(groupId, id, name, description, "NOT_STARTED", null, null, new ArrayList<>());
  }

  public boolean isDeleted() {
    return isDeleted;
  }

  @Override
  public void delete() {
    this.isDeleted = true;
  }

  @Override
  public void restore() {
    this.isDeleted = false;
  }

  public LocalDateTime getScheduledDateTime() {
    return scheduledDateTime;
  }

  public void setScheduledDateTime(LocalDateTime scheduledDateTime) {
    this.scheduledDateTime = scheduledDateTime;
  }

  public int getTaskId() {
    return taskId;
  }

  public String getTaskName() {
    return taskName;
  }

  public String getTaskDescription() {
    return taskDescription;
  }

  public String getTaskStatus() {
    return taskStatus;
  }

  public String getLocation() {
    return location;
  }

  public LocalDate getDeadline() {
    return deadline;
  }

  public List<String> getAssignedMembers() {
    return assignedMembers;
  }

  public String getGroupId() {
    return groupId;
  }
}