package interface_adapters.manage_attachments;

import java.util.ArrayList;
import java.util.List;

public class AttachmentViewModel {
    private final AttachmentState state = new AttachmentState();
    private final List<AttachmentViewModelListener> listeners = new ArrayList<>();

    public AttachmentState getState() { return state; }

    public void addListener(AttachmentViewModelListener listener) { listeners.add(listener); }

    public void fireStateChanged() {
        for (AttachmentViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
