package use_case.manage_attachments;

import entity.Attachment;
import java.util.ArrayList;
import java.util.List;

/**
 * Defines data access operations for managing task attachments.
 */
public interface AttachmentDataAccessInterface {

  /**
   * Saves an attachment to the data store.
   *
   * @param attachment the attachment to save
   */
  void save(Attachment attachment);

  /**
   * Retrieves all attachments associated with a task ID.
   *
   * @param taskId the ID of the task
   * @return the attachments associated with the task
   */
  List<Attachment> getByTaskId(int taskId);

  /**
   * Retrieves all attachments associated with a group ID.
   *
   * @param groupId the ID of the group
   * @return the attachments associated with the group
   */
  List<Attachment> getByGroupId(String groupId);

  /**
   * Attachments of one task in one group. Prefer this over getByTaskId: task ids can be reused
   * (for example when tasks are not persisted), so rows saved by an earlier run could otherwise
   * show up under a new, unrelated task.
   */
  default List<Attachment> getByTask(String groupId, int taskId) {
    final List<Attachment> result = new ArrayList<>();
    for (Attachment attachment : getByTaskId(taskId)) {
      if (attachment.getGroupId().equals(groupId)) {
        result.add(attachment);
      }
    }
    return result;
  }

}

