package interface_adapters.poll.presenters;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores a snapshot of the poll details for undo operations.
 *
 * <p>Preserves the poll title, date and time, and proposed options.
 */
public class PollMemento {
  private final String title;
  private final String dateTime;
  private final List<LocalDateTime> options;

  /**
   * Creates a PollMemento containing a snapshot of the poll details.
   *
   * @param title the poll title
   * @param dateTime the poll date and time
   * @param options the proposed date and time options
   */
  public PollMemento(String title, String dateTime,
                     List<LocalDateTime> options) {
    this.title = title;
    this.dateTime = dateTime;
    this.options = new ArrayList<>(options);
  }

  public String getTitle() {
    return title;
  }

  public String getDateTime() {
    return dateTime;
  }

  public List<LocalDateTime> getOptions() {
    return new ArrayList<>(options);
  }
}