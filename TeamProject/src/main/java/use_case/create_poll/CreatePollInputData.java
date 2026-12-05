package use_case.create_poll;

import entity.Task;
import entity.User;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CreatePollInputData {
    private final String title;
    private final Task task;
    private final User creator;
    private final List<LocalDateTime> options;

    public CreatePollInputData (String title, Task task, User creator, List<LocalDateTime> options) {
        this.title = title;
        this.task = task;
        this.creator = creator;
        this.options = new ArrayList<>(options);
    }

    public String getTitle(){
        return title;
    }

    public Task getTask() {
        return task;
    }

    public User getCreator() {
        return creator;
    }

    public List<LocalDateTime> getOptions() {
        return new ArrayList<>(options);
    }
}
