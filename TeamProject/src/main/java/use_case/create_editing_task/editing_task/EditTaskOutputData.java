package use_case.create_editing_task.editing_task;

import java.time.LocalDate;
import java.util.List;

public class EditTaskOutputData {
  private final int taskId;
  private final String groupId;
  private final String taskName;
  private final String taskDescription;
  private final String taskStatus;
  private final String location;
  private final LocalDate deadline;
  private final List<String> assignedMembers;

  public EditTaskOutputData(
      int id,
      String groupId,
      String name,
      String description,
      String taskStatus,
      String location,
      LocalDate deadline,
      List<String> assignedMembers) {

    this.taskId = id;
    this.groupId = groupId;
    this.taskName = name;
    this.taskDescription = description;

    this.taskStatus = taskStatus;
    this.location = location;
    this.deadline = deadline;
    this.assignedMembers = assignedMembers;
  }

  public int getTaskId() {
    return taskId;
  }

  public String getGroupId() {
    return groupId;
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
}

