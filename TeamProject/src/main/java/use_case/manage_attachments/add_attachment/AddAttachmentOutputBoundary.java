package use_case.manage_attachments.add_attachment;

/**
 * Defines the output boundary for the Add Attachment use case.
 */
public interface AddAttachmentOutputBoundary {
  /**
   * Prepares the view after an attachment has been successfully added.
   *
   * @param outputData the result of the add attachment operation
   */
  void prepareSuccessView(AddAttachmentOutputData outputData);

  /**
   * Prepares the view when adding an attachment fails.
   *
   * @param errorMessage the reason the attachment could not be added
   */
  void prepareFailView(String errorMessage);
}

