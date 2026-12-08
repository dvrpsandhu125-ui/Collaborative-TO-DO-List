package interface_adapters.poll.presenters;

import entity.PollOption;
import entity.User;
import use_case.close_poll.ClosePollInputBoundary;
import use_case.close_poll.ClosePollInputData;

/**
 * Receives requests to close an availability poll and passes them
 * to the close poll use case.
 */
public class ClosePollController {
  private final ClosePollInputBoundary interactor;

  /**
   * Creates a ClosePollController.
   *
   * @param interactor the interactor that handles the close poll operation
   */
  public ClosePollController(ClosePollInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Sends the selected option to the close poll use case for confirmation.
   *
   * @param pollId         the identifier of the poll
   * @param user           the user attempting to close the poll
   * @param selectedOption the option being confirmed
   */
  public void closePoll(int pollId, User user, PollOption selectedOption) {
    ClosePollInputData inputData = new ClosePollInputData(pollId, user, selectedOption);
    interactor.closePoll(inputData);
  }
}