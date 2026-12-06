package interface_adapters.view_models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PollMemento {

    private final List<LocalDateTime> options;

    public PollMemento(List<LocalDateTime> options) {
        this.options = new ArrayList<>(options);
    }

    public List<LocalDateTime> getOptions() {
        return new ArrayList<>(options);
    }
}
