package use_case.close_poll;

import entity.PollOption;
import entity.User;

/**
 * Stores the information required to close an availability poll.
 */
public class ClosePollInputData {
  private final int pollId;
  private final User user;
  private final PollOption selectedOption;

  /**
   * Creates the input data for closing a poll.
   *
   * @param pollId         the identifier of the poll
   * @param user           the user attempting to close the poll
   * @param selectedOption the option being confirmed
   */
  public ClosePollInputData(int pollId, User user, PollOption selectedOption) {
    this.pollId = pollId;
    this.user = user;
    this.selectedOption = selectedOption;
  }

  /**
   * Returns the poll ID.
   *
   * @return the identifier of the poll
   */
  public int getPollId() {
    return pollId;
  }

  /**
   * Returns the user attempting to close the poll.
   *
   * @return the user attempting to close the poll
   */
  public User getUser() {
    return user;
  }

  /**
   * Returns the selected poll option.
   *
   * @return the option selected for confirmation
   */
  public PollOption getSelectedOption() {
    return selectedOption;
  }
}
