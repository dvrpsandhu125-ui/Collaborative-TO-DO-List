package interface_adapters.manage_attachments;

/**
 * Listens for changes to the Attachment View Model.
 */
public interface AttachmentViewModelListener {

  /**
   * Notifies the view that the attachment state has changed.
   */
  void stateChanged();
}

