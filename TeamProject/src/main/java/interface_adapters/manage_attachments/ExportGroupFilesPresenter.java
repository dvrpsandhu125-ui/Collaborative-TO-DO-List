package interface_adapters.manage_attachments;

import use_case.manage_attachments.export_group_files.ExportGroupFilesOutputBoundary;
import use_case.manage_attachments.export_group_files.ExportGroupFilesOutputData;

/**
 * Presents the results of the Export Group Files use case.
 */
public class ExportGroupFilesPresenter implements ExportGroupFilesOutputBoundary {
  private final AttachmentViewModel viewModel;

  /**
   * Creates an ExportGroupFilesPresenter.
   *
   * @param viewModel the view model used to display export results
   */
  public ExportGroupFilesPresenter(AttachmentViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(ExportGroupFilesOutputData outputData) {
    String message = "Saved " + outputData.getExportedCount()
            + " file(s) to " + outputData.getDestinationPath() + ".";
    if (outputData.getSkippedCount() > 0) {
      message += " " + outputData.getSkippedCount() + " could not be downloaded.";
    }
    viewModel.getState().setMessage(message, outputData.getSkippedCount() > 0);
    viewModel.fireStateChanged();
  }

  @Override
  public void prepareFailView(String errorMessage) {
    viewModel.getState().setMessage(errorMessage, true);
    viewModel.fireStateChanged();
  }
}
