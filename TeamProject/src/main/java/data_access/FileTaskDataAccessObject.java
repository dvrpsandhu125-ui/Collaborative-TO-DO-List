package data_access;

import entity.Task;
import entity.User;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import data_access.FileUserDataAccessObject;
import use_case.create_editing_task.CreateTaskDataAccessInterface;
import use_case.create_editing_task.EditTaskDataAccessInterface;
import use_case.manage_attachments.add_attachment.TaskLookupInterface;
import use_case.trash.TrashDataAccessInterface;

/**
 * Provides CSV-based persistence for task records.
 *
 * <p>Supports saving, retrieving, and generating identifiers for tasks.
 * Task records include assigned members, deadlines, scheduled dates,
 * and deletion status.
 */
public class FileTaskDataAccessObject implements CreateTaskDataAccessInterface,
    EditTaskDataAccessInterface, TrashDataAccessInterface, TaskLookupInterface {

  private static final String HEADER =
      "groupId,task_id,task_name,task_description,task_status,location,deadline,"
          +
          "scheduledDateTime,assignedMembers,is_deleted";

  private final File csvFile;
  private final Map<String, Integer> headers = new LinkedHashMap<>();
  private final Map<Integer, Task> tasks = new HashMap<>();
  private final FileUserDataAccessObject userDataAccessObject;

  private int nextId = 1;

  /**
   * Construct this DAO for saving to and reading from a local file.
   *
   * @param csvPath              the path of the file to save to
   * @param userDataAccessObject used to turn saved assignee IDs into user objects
   * @throws RuntimeException if there is an IOException when accessing the file
   */
  public FileTaskDataAccessObject(String csvPath, FileUserDataAccessObject userDataAccessObject) {

    csvFile = new File(csvPath);
    this.userDataAccessObject = userDataAccessObject;

    headers.put("groupId", 0);
    headers.put("task_id", 1);
    headers.put("task_name", 2);
    headers.put("task_description", 3);
    headers.put("task_status", 4);
    headers.put("location", 5);
    headers.put("deadline", 6);
    headers.put("scheduledDateTime", 7);
    headers.put("assignedMembers", 8);
    headers.put("is_deleted", 9);


    if (csvFile.length() == 0) {
      save();
    } else {

      try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
        final String header = reader.readLine();

        if (!header.equals(HEADER)) {
          throw new RuntimeException(
              String.format("header should be%n: %s%n but was:%n%s", HEADER, header));
        }

        // "groupId,task_id,task_name,task_description,task_status,location,deadline,
        // scheduledDateTime,assignedMembers,is_deleted"

        String row;
        while ((row = reader.readLine()) != null) {
          final String[] col = row.split(",");
          final String groupId = String.valueOf(col[headers.get("groupId")]);
          final int taskId = Integer.parseInt(col[headers.get("task_id")]);
          final String taskName = String.valueOf(col[headers.get("task_name")]);
          final String taskDescription = String.valueOf(col[headers.get("task_description")]);
          final String taskStatus = String.valueOf(col[headers.get("task_status")]);
          final String location = String.valueOf(col[headers.get("location")]);
          final String deadlineText = String.valueOf(col[headers.get("deadline")]);
          final String scheduledText = String.valueOf(col[headers.get("scheduledDateTime")]);
          final String assigneeText = String.valueOf(col[headers.get("assignedMembers")]);
          final boolean isDeleted = Boolean.parseBoolean(col[headers.get("is_deleted")]);

          final LocalDate deadline = deadlineText.isEmpty() ? null : LocalDate.parse(deadlineText);
          final LocalDateTime scheduled =
              scheduledText.isEmpty() ? null : LocalDateTime.parse(scheduledText);

          final List<String> assignees = new ArrayList<>();
          if (!assigneeText.isEmpty()) {
            for (String userId : assigneeText.split(";")) {
              final User user = userDataAccessObject.get(userId);
              if (user != null) {
                assignees.add(user.getName());
              }
            }
          }

          final Task task =
              new Task(groupId, taskId, taskName, taskDescription, taskStatus, deadline,
                  location.isEmpty() ? null : location, assignees);
          task.setScheduledDateTime(scheduled);
          if (isDeleted) {
            task.delete();
          }

          tasks.put(taskId, task);


        }
      } catch (IOException ex) {
        throw new RuntimeException(ex);
      }
    }
  }

  /**
   * Writes all task records from memory to the CSV file.
   *
   * @throws RuntimeException if an error occurs while writing the file
   */
  private void save() {
    final BufferedWriter writer;
    try {
      writer = new BufferedWriter(new FileWriter(csvFile));
      writer.write(String.join(",", headers.keySet()));
      writer.newLine();

      for (Task task : tasks.values()) {
        final List<String> assigneeNames = new ArrayList<>(task.getAssignedMembers());
        final String line = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
            task.getGroupId(),
            task.getTask_id(),
            task.getTask_name(),
            task.getTask_description() == null ? "" : task.getTask_description(),
            task.getTask_status(), task.getLocation() == null ? "" : task.getLocation(),
            task.getDeadline() == null ? "" : task.getDeadline(),
            task.getScheduledDateTime() == null ? "" : task.getScheduledDateTime(),
            String.join(";", assigneeNames),
            task.isDeleted());
        writer.write(line);
        writer.newLine();
      }

      writer.close();

    } catch (IOException ex) {
      throw new RuntimeException(ex);
    }
  }

  @Override
  public void saveTask(Task task) {
    tasks.put(task.getTask_id(), task);
    save();
  }

  @Override
  public Task getTask(int taskId) {
    return tasks.get(taskId);
  }

  @Override
  public List<Task> getTasksByGroup(String groupId) {
    final List<Task> result = new ArrayList<>();
    for (Task task: tasks.values()) {
      if (task.getGroupId().equals(groupId)) {
        result.add(task);
      }
    }
    return result;
  }

  @Override
  public int generateTaskId() {
    for (int id : tasks.keySet()) {
      if (id >= nextId) {
        nextId = id + 1;
      }
    }
    return nextId++;
  }

  @Override
  public String getGroupIdOfTask(int taskId) {
    final Task task = tasks.get(taskId);
    return task == null ? null : task.getGroupId();
  }
}