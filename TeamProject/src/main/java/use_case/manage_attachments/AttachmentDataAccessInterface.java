package use_case.manage_attachments;

import entity.Attachment;
import java.util.List;

public interface AttachmentDataAccessInterface {
    void save(Attachment attachment);

    List<Attachment> getByTaskId(int taskId);

    List<Attachment> getByGroupId(String groupId);
}

