package use_case.create_poll;

import entity.Task;
import entity.User;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores the information required to create an availability poll.
 * This includes the poll title, associated task, creator, and proposed
 * date and time options.
 */
public class CreatePollInputData {
  private final String title;
  private final Task task;
  private final User creator;
  private final List<LocalDateTime> options;

  /**
   * Creates the input data for the create poll use case.
   *
   * @param title   the title of the poll
   * @param task    the task associated with the poll
   * @param creator the user creating the poll
   * @param options the proposed date and time options
   */
  public CreatePollInputData(String title, Task task, User creator, List<LocalDateTime> options) {
    this.title = title;
    this.task = task;
    this.creator = creator;
    this.options = new ArrayList<>(options);
  }

  /**
   * Returns the poll title.
   *
   * @return the title of the poll
   */
  public String getTitle() {
    return title;
  }

  /**
   * Returns the associated task.
   *
   * @return the task associated with the poll
   */
  public Task getTask() {
    return task;
  }

  /**
   * Returns the poll creator.
   *
   * @return the user creating the poll
   */
  public User getCreator() {
    return creator;
  }

  /**
   * Returns a copy of the proposed date and time options.
   *
   * @return the proposed date and time options
   */
  public List<LocalDateTime> getOptions() {
    return new ArrayList<>(options);
  }
}
