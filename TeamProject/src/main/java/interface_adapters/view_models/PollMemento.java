package interface_adapters.view_models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PollMemento {

    private final String title;
    private final List<LocalDateTime> options;

    public PollMemento(String title, List<LocalDateTime> options) {
        this.title = title;
        this.options = new ArrayList<>(options);
    }

    public String getTitle() {
        return title;
    }

    public List<LocalDateTime> getOptions() {
        return new ArrayList<>(options);
    }
}
