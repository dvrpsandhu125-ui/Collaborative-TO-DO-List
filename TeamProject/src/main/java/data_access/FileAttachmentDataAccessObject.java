package data_access;

import entity.Attachment;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import use_case.manage_attachments.AttachmentDataAccessInterface;

/**
 * Provides CSV-based persistence for attachment records.
 *
 * <p>Attachment metadata is stored locally, while the actual files
 * are stored in Cloudinary.
 */
public class FileAttachmentDataAccessObject implements AttachmentDataAccessInterface {
  private static final List<String> HEADER = Arrays.asList(
      "taskId",
      "groupId",
      "fileName",
      "url",
      "publicId",
      "resourceType",
      "sizeBytes",
      "uploadedBy");

  private final Path path;
  private final List<Attachment> attachments = new ArrayList<>();

  /**
   * Initializes the attachment data access object and loads existing records.
   *
   * @param filePath the path to the CSV file
   * @throws UncheckedIOException if the file cannot be read
   */
  public FileAttachmentDataAccessObject(String filePath) {
    this.path = Paths.get(filePath);
    load();
  }

  /**
   * Loads attachment records from the CSV file into memory.
   *
   * <p>Skips the header and records containing missing fields
   * or invalid numeric values.
   *
   * @throws UncheckedIOException if the file cannot be read
   */
  private void load() {
    final List<List<String>> rows;
    try {
      rows = CsvFiles.read(path);
    } catch (IOException e) {
      throw new UncheckedIOException("Could not read " + path, e);
    }
    for (List<String> row : rows) {
      if (row.size() < 8 || "taskId".equals(row.get(0))) {
        continue;                                   // header or damaged row
      }
      try {
        attachments.add(new Attachment(Integer.parseInt(row.get(0)), row.get(1), row.get(2),
            row.get(3), row.get(4), row.get(5), Long.parseLong(row.get(6)), row.get(7)));
      } catch (NumberFormatException e) {
        // skip rows with a bad number
      }
    }
  }

  /**
   * Writes all attachment records from memory to the CSV file.
   *
   * @throws UncheckedIOException if the file cannot be written
   */
  private void persist() {
    final List<List<String>> rows = new ArrayList<>();
    rows.add(HEADER);
    for (Attachment a : attachments) {
      rows.add(Arrays.asList(String.valueOf(a.getTaskId()),
          a.getGroupId(),
          a.getFileName(),
          a.getUrl(),
          a.getPublicId(),
          a.getResourceType(),
          String.valueOf(a.getSizeBytes()), a.getUploadedBy()));
    }
    try {
      CsvFiles.write(path, rows);
    } catch (IOException e) {
      throw new UncheckedIOException("Could not write " + path, e);
    }
  }

  /**
   * Saves an attachment record to memory and the CSV file.
   *
   * <p>Removes the newly added record from memory if persistence fails.
   *
   * @param attachment the attachment to save
   * @throws RuntimeException if persistence fails
   */
  @Override
  public void save(Attachment attachment) {
    attachments.add(attachment);
    try {
      persist();
    } catch (RuntimeException e) {
      attachments.remove(attachment);                 // keep memory and file in step
      throw e;
    }
  }

  /**
   * Retrieves all attachments associated with the specified task.
   *
   * @param taskId the unique identifier of the task
   * @return a list of attachments associated with the task
   */
  @Override
  public List<Attachment> getByTaskId(int taskId) {
    final List<Attachment> result = new ArrayList<>();
    for (Attachment a : attachments) {
      if (a.getTaskId() == taskId) {
        result.add(a);
      }
    }
    return result;
  }

  /**
   * Retrieves all attachments associated with the specified group.
   *
   * @param groupId the unique identifier of the group
   * @return a list of attachments associated with the group
   */
  @Override
  public List<Attachment> getByGroupId(String groupId) {
    final List<Attachment> result = new ArrayList<>();
    for (Attachment a : attachments) {
      if (a.getGroupId().equals(groupId)) {
        result.add(a);
      }
    }
    return result;
  }
}

