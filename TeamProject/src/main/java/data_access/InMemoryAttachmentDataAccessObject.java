package data_access;

import entity.Attachment;
import java.util.ArrayList;
import java.util.List;
import use_case.manage_attachments.AttachmentDataAccessInterface;

/**
 * Provides in-memory storage for attachment records.
 *
 * <p>Supports saving attachments and retrieving them by task or group
 * identifiers. Stored records are not persisted after the application closes.
 */
public class InMemoryAttachmentDataAccessObject implements AttachmentDataAccessInterface {
  private final List<Attachment> attachments = new ArrayList<>();

  /**
   * Saves an attachment to the in-memory collection.
   *
   * @param attachment the attachment to save
   */
  @Override
  public void save(Attachment attachment) {
    attachments.add(attachment);
  }

  /**
   * Retrieves all attachments associated with a specified task.
   *
   * @param taskId the unique identifier of the task
   * @return the list of attachments associated with the task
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