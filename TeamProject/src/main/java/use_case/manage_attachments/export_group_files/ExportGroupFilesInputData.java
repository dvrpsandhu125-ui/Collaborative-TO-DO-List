package use_case.manage_attachments.export_group_files;

import java.io.File;

/**
 * Stores the input data required for the Export Group Files use case.
 */
public class ExportGroupFilesInputData {
  private final String requesterUsername;
  private final String groupId;
  private final File destination;

  /**
   * Creates input data for exporting a group's attachments.
   *
   * @param requesterUsername the username of the user requesting the export
   * @param groupId the ID of the group whose files will be exported
   * @param destination the destination file for the exported archive
   */
  public ExportGroupFilesInputData(String requesterUsername, String groupId, File destination) {
    this.requesterUsername = requesterUsername;
    this.groupId = groupId;
    this.destination = destination;
  }

  public String getRequesterUsername() {
    return requesterUsername;
  }

  public String getGroupId() {
    return groupId;
  }

  public File getDestination() {
    return destination;
  }
}

