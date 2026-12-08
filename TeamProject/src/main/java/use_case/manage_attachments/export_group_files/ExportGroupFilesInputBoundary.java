package use_case.manage_attachments.export_group_files;

/**
 * Defines the input boundary for the Export Group Files use case.
 */
public interface ExportGroupFilesInputBoundary {

  /**
   * Executes the Export Group Files use case.
   *
   * @param inputData the information required to export the group files
   */
  void execute(ExportGroupFilesInputData inputData);
}

