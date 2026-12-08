package use_case.manage_attachments.export_group_files;

/**
 * Defines the output boundary for the Export Group Files use case.
 */
public interface ExportGroupFilesOutputBoundary {

  /**
   * Prepares the view after the group files have been successfully exported.
   *
   * @param outputData the result of the export operation
   */
  void prepareSuccessView(ExportGroupFilesOutputData outputData);

  /**
   * Prepares the view when exporting group files fails.
   *
   * @param errorMessage the reason the export operation failed
   */
  void prepareFailView(String errorMessage);
}
