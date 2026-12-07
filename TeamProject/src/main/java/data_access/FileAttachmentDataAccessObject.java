package data_access;

import entity.Attachment;
import use_case.manage_attachments.AttachmentDataAccessInterface;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Attachment records in a CSV file (the files themselves live in Cloudinary). */
public class FileAttachmentDataAccessObject implements AttachmentDataAccessInterface {
    private static final List<String> HEADER = Arrays.asList(
            "taskId", "groupId", "fileName", "url", "publicId", "resourceType", "sizeBytes", "uploadedBy");

    private final Path path;
    private final List<Attachment> attachments = new ArrayList<>();

    public FileAttachmentDataAccessObject(String filePath) {
        this.path = Paths.get(filePath);
        load();
    }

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

    private void persist() {
        final List<List<String>> rows = new ArrayList<>();
        rows.add(HEADER);
        for (Attachment a : attachments) {
            rows.add(Arrays.asList(String.valueOf(a.getTaskId()), a.getGroupId(), a.getFileName(), a.getUrl(),
                    a.getPublicId(), a.getResourceType(), String.valueOf(a.getSizeBytes()), a.getUploadedBy()));
        }
        try {
            CsvFiles.write(path, rows);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not write " + path, e);
        }
    }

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

