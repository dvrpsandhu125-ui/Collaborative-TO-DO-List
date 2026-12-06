package interface_adapters.trash;

import java.util.ArrayList;
import java.util.List;

public class TrashViewModel {
    public static final String VIEW_NAME = "trash";
    private List<TrashItem> activeItems = new ArrayList<>();
    private List<TrashItem> trashedItems = new ArrayList<>();
    private String message = "";
    private boolean isError = false;
    private final List<Runnable> listeners = new ArrayList<>();

    public List<TrashItem> getActiveItems() {
        return activeItems;
    }

    public List<TrashItem> getTrashedItems() {
        return trashedItems;
    }

    public String getMessage() {
        return message;
    }

    public boolean isError() {
        return isError;
    }

    public void setState(List<TrashItem> active, List<TrashItem> trashed, String message, boolean isError) {
        this.activeItems = active;
        this.trashedItems = trashed;
        this.message = message;
        this.isError = isError;
        for (Runnable listener : listeners) {
            listener.run();
        }
    }

    public void addListener(Runnable listener) {
        listeners.add(listener);
    }
}
