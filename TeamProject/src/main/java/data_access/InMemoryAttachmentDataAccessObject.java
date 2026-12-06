package data_access;

import entity.Attachment;
import use_case.manage_attachments.AttachmentDataAccessInterface;

import java.util.ArrayList;
import java.util.List;


public class InMemoryAttachmentDataAccessObject implements AttachmentDataAccessInterface {
    private final List<Attachment> attachments = new ArrayList<>();

    @Override
    public void save(Attachment attachment) { attachments.add(attachment); }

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
