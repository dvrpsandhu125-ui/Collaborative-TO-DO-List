package use_case.manage_attachments.export_group_files;

import use_case.manage_attachments.AttachmentDataAccessInterface;
import data_access.InMemoryAttachmentDataAccessObject;
import use_case.create_edit_group.GroupDataAccessInterface;
import entity.Attachment;
import entity.Group;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Builds one ZIP of every attachment in a group. Files are fetched from their storage URLs and
 * zipped locally, so it works for every file type and does not depend on the storage service's
 * archive feature. Files already downloaded are held in memory until the ZIP is written.
 */
public class ExportGroupFilesInteractor implements ExportGroupFilesInputBoundary {
    private final GroupDataAccessInterface groupDataAccess;
    private final AttachmentDataAccessInterface attachmentDataAccess;
    private final FileDownloader downloader;
    private final ExportGroupFilesOutputBoundary presenter;

    public ExportGroupFilesInteractor(GroupDataAccessInterface groupDataAccess,
                                      InMemoryAttachmentDataAccessObject attachmentDataAccess,
                                      FileDownloader downloader,
                                      ExportGroupFilesOutputBoundary presenter) {
        this.groupDataAccess = groupDataAccess;
        this.attachmentDataAccess = attachmentDataAccess;
        this.downloader = downloader;
        this.presenter = presenter;
    }

    @Override
    public void execute(ExportGroupFilesInputData inputData) {
        final Group group = groupDataAccess.get(inputData.getGroupId());
        final File destination = inputData.getDestination();

        if (group == null) {
            presenter.prepareFailView("Group not found.");
        } else if (!group.isMember(inputData.getRequesterUsername())) {
            presenter.prepareFailView("Only group members can download group files.");
        } else if (!isValidDestination(destination)) {
            presenter.prepareFailView("Choose a valid place to save the ZIP file.");
        } else {
            final List<Attachment> attachments = attachmentDataAccess.getByGroupId(group.getId());
            if (attachments.isEmpty()) {
                presenter.prepareFailView("This group has no attachments.");
            } else {
                export(attachments, destination);
            }
        }
    }

    private void export(List<Attachment> attachments, File destination) {
        final Map<String, byte[]> entries = new LinkedHashMap<>();
        int skipped = 0;

        for (Attachment attachment : attachments) {
            try {
                final byte[] data = downloader.download(attachment.getUrl());
                entries.put(uniqueEntryName(entries, attachment), data);
            } catch (IOException e) {
                skipped++;
            }
        }

        if (entries.isEmpty()) {
            presenter.prepareFailView("None of the files could be downloaded. Please try again.");
            return;
        }

        try (ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(destination))) {
            for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
                zip.putNextEntry(new ZipEntry(entry.getKey()));
                zip.write(entry.getValue());
                zip.closeEntry();
            }
        } catch (IOException e) {
            destination.delete();
            presenter.prepareFailView("Could not write the ZIP file.");
            return;
        }
        presenter.prepareSuccessView(
                new ExportGroupFilesOutputData(destination.getPath(), entries.size(), skipped));
    }

    private static boolean isValidDestination(File destination) {
        if (destination == null || destination.isDirectory()) {
            return false;
        }
        final File parent = destination.getAbsoluteFile().getParentFile();
        return parent != null && parent.isDirectory();
    }

    /** "task<id>/<file name>", made safe for a ZIP and unique within it. */
    private static String uniqueEntryName(Map<String, byte[]> existing, Attachment attachment) {
        String safe = attachment.getFileName() == null ? "" : attachment.getFileName().replaceAll("[\\\\/:*?\"<>|]", "_").trim();
        if (safe.isEmpty()) {
            safe = "file";
        }
        final String prefix = "task" + attachment.getTaskId() + "/";
        final int dot = safe.lastIndexOf('.');
        final String base = dot > 0 ? safe.substring(0, dot) : safe;
        final String extension = dot > 0 ? safe.substring(dot) : "";

        String name = prefix + safe;
        int copy = 2;
        while (existing.containsKey(name)) {
            name = prefix + base + " (" + copy + ")" + extension;
            copy++;
        }
        return name;
    }
}
