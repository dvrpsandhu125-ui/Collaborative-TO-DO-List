package use_case.manage_attachments.export_group_files;

/**
 * Stores the output data produced by the Export Group Files use case.
 */
public class ExportGroupFilesOutputData {
  private final String destinationPath;
  private final int exportedCount;
  private final int skippedCount;

  /**
   * Creates output data for a group file export operation.
   *
   * @param destinationPath the path where the ZIP archive was saved
   * @param exportedCount the number of successfully exported files
   * @param skippedCount the number of files that could not be downloaded
   */
  public ExportGroupFilesOutputData(String destinationPath, int exportedCount, int skippedCount) {
    this.destinationPath = destinationPath;
    this.exportedCount = exportedCount;
    this.skippedCount = skippedCount;
  }

  /**
   * Returns the path where the ZIP archive was saved.
   *
   * @return the destination path
   */
  public String getDestinationPath() {
    return destinationPath;
  }

  public int getExportedCount() {
    return exportedCount;
  }

  public int getSkippedCount() {
    return skippedCount;
  }
}

