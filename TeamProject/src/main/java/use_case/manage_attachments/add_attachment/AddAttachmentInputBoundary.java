package use_case.manage_attachments.add_attachment;

/**
 * Defines the input boundary for the Add Attachment use case.
 */
public interface AddAttachmentInputBoundary {

  /**
   * Executes the Add Attachment use case.
   *
   * @param inputData the information required to add an attachment
   */
  void execute(AddAttachmentInputData inputData);
}

