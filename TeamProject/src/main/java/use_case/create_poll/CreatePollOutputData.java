package use_case.create_poll;

import java.util.List;

/**
 * Stores the output information produced after creating an availability poll.
 */
public class CreatePollOutputData {
  private final int pollId;
  private final String title;
  private final List<String> options;

  /**
   * Creates the output data for a successfully created poll.
   *
   * @param pollId  the identifier of the created poll
   * @param title   the title of the created poll
   * @param options the options belonging to the poll
   */
  public CreatePollOutputData(int pollId, String title, List<String> options) {
    this.pollId = pollId;
    this.title = title;
    this.options = options;
  }

  /**
   * Returns the poll ID.
   *
   * @return the identifier of the created poll
   */
  public int getPollId() {
    return pollId;
  }

  /**
   * Returns the poll title.
   *
   * @return the title of the created poll
   */
  public String getTitle() {
    return title;
  }

  /**
   * Returns the poll options.
   *
   * @return the options belonging to the created poll
   */
  public List<String> getOptions() {
    return options;
  }
}
