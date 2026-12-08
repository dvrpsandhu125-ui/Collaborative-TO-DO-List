package use_case.create_editing_task.editing_task;

import java.time.LocalDate;
import java.util.List;

/**
 * Stores the input data required to edit a task.
 */

public class EditTaskInputData {
  private final String groupId;
  private final int taskId;
  private final String name;
  private final String description;
  private final String status;
  private final LocalDate deadline;
  private final String location;
  private final List<String> assignedMembers;

  /**
   * Creates input data for editing a task.
   *
   * @param groupId the identifier of the group containing the task
   * @param taskId the identifier of the task being edited
   * @param name the updated task name
   * @param description the updated task description
   * @param status the updated task status
   * @param deadline the updated task deadline
   * @param location the updated task location
   * @param assignedMembers the updated list of assigned members
   */
  public EditTaskInputData(
      String groupId,
      int taskId,
      String name,
      String description,
      String status,
      LocalDate deadline,
      String location,
      List<String> assignedMembers) {

    this.groupId = groupId;
    this.taskId = taskId;
    this.name = name;
    this.description = description;
    this.status = status;
    this.deadline = deadline;
    this.location = location;
    this.assignedMembers = assignedMembers;
  }

  /**
   * Returns the task name.
   *
   * @return the task name
   */

  public String getName() {
    return name;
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

  public String getGroupId() {
    return groupId;
  }

  public int getTaskId() {
    return taskId;
  }

}

