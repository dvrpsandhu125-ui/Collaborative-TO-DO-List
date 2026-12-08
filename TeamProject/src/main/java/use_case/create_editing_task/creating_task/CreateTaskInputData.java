package use_case.create_editing_task.creating_task;

import java.time.LocalDate;
import java.util.List;

/**
 * Stores the input data required to create a task.
 */

public class CreateTaskInputData {
  private final String groupId;
  private final String name;
  private final String description;
  private final String status;
  private final LocalDate deadline;
  private final String location;
  private final List<String> assignedMembers;

  /**
   * Creates input data for creating a task.
   *
   * @param groupId the identifier of the group the task belongs to
   * @param name the name of the task
   * @param description the task description
   * @param status the current status of the task
   * @param deadline the task deadline
   * @param location the task location
   * @param assignedMembers the usernames of members assigned to the task
   */
  public CreateTaskInputData(
      String groupId,
      String name,
      String description,
      String status,
      LocalDate deadline,
      String location,
      List<String> assignedMembers) {

    this.groupId = groupId;
    this.name = name;
    this.description = description;
    this.status = status;
    this.deadline = deadline;
    this.location = location;
    this.assignedMembers = assignedMembers;
  }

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

}
