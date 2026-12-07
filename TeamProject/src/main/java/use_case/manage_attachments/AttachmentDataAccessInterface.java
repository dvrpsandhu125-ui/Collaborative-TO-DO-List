package use_case.manage_attachments;

import entity.Attachment;

import java.util.ArrayList;
import java.util.List;

public interface AttachmentDataAccessInterface {
  void save(Attachment attachment);

  List<Attachment> getByTaskId(int taskId);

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

