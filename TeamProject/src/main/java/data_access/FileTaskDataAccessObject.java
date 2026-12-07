package data_access;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import entity.Task;
import entity.User;
import use_case.create_editing_task.CreateTaskDataAccessInterface;
import use_case.create_editing_task.EditTaskDataAccessInterface;


public class FileTaskDataAccessObject implements CreateTaskDataAccessInterface, EditTaskDataAccessInterface {

    private static final String HEADER = "groupId,task_id,task_name,task_description,task_status,location,deadline,scheduledDateTime,assignedMembers,is_deleted";

    private final File csvFile;
    private final Map<String, Integer> headers = new LinkedHashMap<>();
    private final Map<Integer, Task> tasks = new HashMap<>();
    private final FileUserDataAccessObject userDataAccessObject;

    private int nextId = 1;

    /**
     * Construct this DAO for saving to and reading from a local file.
     * @param csvPath the path of the file to save to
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
        }
        else {

            try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
                final String header = reader.readLine();

                if (!header.equals(HEADER)) {
                    throw new RuntimeException(String.format("header should be%n: %s%n but was:%n%s", HEADER, header));
                }

                // "groupId,task_id,task_name,task_description,task_status,location,deadline,scheduledDateTime,assignedMembers,is_deleted"

                String row;
                while ((row = reader.readLine()) != null) {
                    final String[] col = row.split(",");
                    final String groupId = String.valueOf(col[headers.get("groupId")]);
                    final int task_id = Integer.parseInt(col[headers.get("task_id")]);
                    final String task_name = String.valueOf(col[headers.get("task_name")]);
                    final String task_description = String.valueOf(col[headers.get("task_description")]);
                    final String task_status = String.valueOf(col[headers.get("task_status")]);
                    final String location = String.valueOf(col[headers.get("location")]);
                    final String deadlineText = String.valueOf(col[headers.get("deadline")]);
                    final String scheduledText = String.valueOf(col[headers.get("scheduledDateTime")]);
                    final String assigneeText = String.valueOf(col[headers.get("assignedMembers")]);
                    final boolean is_deleted = Boolean.parseBoolean(col[headers.get("is_deleted")]);

                    final LocalDate deadline = deadlineText.isEmpty() ? null : LocalDate.parse(deadlineText);
                    final LocalDateTime scheduled = scheduledText.isEmpty() ? null : LocalDateTime.parse(scheduledText);

                    final List<String> assignees = new ArrayList<>();
                    if (!assigneeText.isEmpty()) {
                        for (String userId : assigneeText.split(";")) {
                            final User user = userDataAccessObject.get(userId);
                            if (user != null) {
                                assignees.add(userId);
                            }
                        }
                    }

                    final Task task = new Task(groupId, task_id, task_name, task_description, task_status, deadline, location.isEmpty() ? null : location, assignees);
                    task.setScheduledDateTime(scheduled);
                    if (is_deleted) {
                        task.delete();
                    }

                    tasks.put(task_id, task);


                }
            }
            catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private void save() {
        final BufferedWriter writer;
        try {
            writer = new BufferedWriter(new FileWriter(csvFile));
            writer.write(String.join(",", headers.keySet()));
            writer.newLine();

            for (Task task : tasks.values()) {
                final List<String> assigneeIds = new ArrayList<>();
                for (String userId: task.getAssignedMembers()){
                    assigneeIds.add(userId);
                }
                final String line = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
                        task.getGroupId(),
                        task.getTask_id(),
                        task.getTask_name(),
                        task.getTask_description() == null ? "" : task.getTask_description(),
                        task.getTask_status(),
                        task.getLocation() == null ? "" : task.getLocation(),
                        task.getDeadline() == null ? "" : task.getDeadline(),
                        task.getScheduledDateTime() == null ? "" : task.getScheduledDateTime(),
                        String.join(";", assigneeIds),
                        task.isDeleted());
                writer.write(line);
                writer.newLine();
            }

            writer.close();

        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void saveTask(Task task) {
        tasks.put(task.getTask_id(), task);
        save();
    }

    @Override
    public Task getTask(int task_id) {
        return tasks.get(task_id);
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
}
