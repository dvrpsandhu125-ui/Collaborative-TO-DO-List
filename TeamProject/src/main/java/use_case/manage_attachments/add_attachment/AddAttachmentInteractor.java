package use_case.manage_attachments.add_attachment;

import entity.Attachment;
import entity.Group;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import use_case.create_edit_group.GroupDataAccessInterface;
import use_case.manage_attachments.AttachmentDataAccessInterface;

/**
 * Implements the Add Attachment use case.
 */
public class AddAttachmentInteractor implements AddAttachmentInputBoundary {
  public static final long MAX_FILE_BYTES = 10L * 1024 * 1024;
  public static final int MAX_ATTACHMENTS_PER_TASK = 5;
  public static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(
          Arrays.asList("png", "jpg", "jpeg", "gif", "pdf", "docx", "txt"));

  private final TaskLookupInterface taskLookup;
  private final GroupDataAccessInterface groupDataAccess;
  private final AttachmentDataAccessInterface attachmentDataAccess;
  private final FileStorageGateway storage;
  private final AddAttachmentOutputBoundary presenter;

  /**
   * Creates an AddAttachmentInteractor.
   *
   * @param taskLookup provides access to task information
   * @param groupDataAccess provides access to group information
   * @param attachmentDataAccess provides access to attachment data
   * @param storage handles file uploads and deletions
   * @param presenter presents the result of the add attachment operation
   */

  public AddAttachmentInteractor(TaskLookupInterface taskLookup,
                                 GroupDataAccessInterface groupDataAccess,
                                 AttachmentDataAccessInterface attachmentDataAccess,
                                 FileStorageGateway storage,
                                 AddAttachmentOutputBoundary presenter) {
    this.taskLookup = taskLookup;
    this.groupDataAccess = groupDataAccess;
    this.attachmentDataAccess = attachmentDataAccess;
    this.storage = storage;
    this.presenter = presenter;
  }

  @Override
  public void execute(AddAttachmentInputData inputData) {
    final String groupId = taskLookup.getGroupIdOfTask(inputData.getTaskId());
    final Group group = groupId == null ? null : groupDataAccess.get(groupId);
    final File file = inputData.getFile();

    if (group == null) {
      presenter.prepareFailView("Task not found.");
    } else if (!group.isMember(inputData.getRequesterUsername())) {
      presenter.prepareFailView("Only group members can add attachments.");
    } else if (file == null || !file.isFile() || !file.canRead()) {
      presenter.prepareFailView("File not found.");
    } else if (file.length() > MAX_FILE_BYTES) {
      presenter.prepareFailView("File is too large (max 10 MB).");
    } else if (!ALLOWED_EXTENSIONS.contains(extensionOf(file.getName()))) {
      presenter.prepareFailView("File type not allowed.");
    } else if (isAlreadyAttached(inputData.getTaskId(), file.getName())) {
      presenter.prepareFailView("\"" + file.getName() + "\" is already attached to this task.");
    } else if (attachmentDataAccess.getByTaskId(inputData.getTaskId()).size()
            >= MAX_ATTACHMENTS_PER_TASK) {
      presenter.prepareFailView(
              "A task can have at most " + MAX_ATTACHMENTS_PER_TASK + " attachments.");
    } else {
      upload(inputData, group, file);
    }
  }

    private void upload(AddAttachmentInputData inputData, Group group, File file) {
        final StoredFile stored;
        try {
            stored = storage.upload(file, "todo/" + group.getId());
        } catch (StorageUnavailableException e) {
            presenter.prepareFailView("Project file storage is unavailable. Contact the project team.");
            return;
        } catch (StorageException e) {
            presenter.prepareFailView("Upload failed. Please try again.");
            return;
        }

    final Attachment attachment = new Attachment(
            inputData.getTaskId(), group.getId(), file.getName(),
            stored.getUrl(), stored.getPublicId(), stored.getResourceType(),
            stored.getSizeBytes(), inputData.getRequesterUsername());
    try {
      attachmentDataAccess.save(attachment);
    } catch (RuntimeException e) {
      try {
        storage.delete(stored.getPublicId(), stored.getResourceType());   // avoid an orphaned file
      } catch (StorageException ignored) {
        // nothing more we can do
      }
      presenter.prepareFailView("The attachment could not be saved. Please try again.");
      return;
    }
    presenter.prepareSuccessView(
            new AddAttachmentOutputData(inputData.getTaskId(), file.getName(), stored.getUrl()));
  }

  private boolean isAlreadyAttached(int taskId, String fileName) {
    for (Attachment existing : attachmentDataAccess.getByTaskId(taskId)) {
      if (existing.getFileName().equalsIgnoreCase(fileName)) {
        return true;
      }
    }
    return false;
  }

  private static String extensionOf(String fileName) {
    final int dot = fileName.lastIndexOf('.');
    return dot < 0 ? "" : fileName.substring(dot + 1).toLowerCase(Locale.ROOT);
  }
}
