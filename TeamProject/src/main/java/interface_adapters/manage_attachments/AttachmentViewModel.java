package interface_adapters.manage_attachments;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Attachment view.
 * Stores attachment state and notifies listeners when the state changes.
 */
public class AttachmentViewModel {
  private final AttachmentState state = new AttachmentState();
  private final List<AttachmentViewModelListener> listeners = new ArrayList<>();

  public AttachmentState getState() {
    return state;
  }

  /**
   * Adds a listener to be notified when the attachment state changes.
   *
   * @param listener the listener to add
   */
  public void addListener(AttachmentViewModelListener listener) {
    listeners.add(listener);
  }

  /**
   * Notifies all registered listeners that the attachment state has changed.
   */
  public void fireStateChanged() {
    for (AttachmentViewModelListener listener : listeners) {
      listener.stateChanged();
    }
  }
}
