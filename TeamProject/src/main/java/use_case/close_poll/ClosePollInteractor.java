package use_case.close_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;

/**
 * Implements the close poll use case.
 *
 * <p>Retrieves the poll, confirms the selected option, and saves the updated poll.
 * The selected date and time is used to schedule the associated task.
 */
public class ClosePollInteractor implements ClosePollInputBoundary {
  private final PollDataAccessInterface pollDataAccess;
  private final ClosePollOutputBoundary presenter;
  /**
   * Creates a ClosePollInteractor.
   *
   * @param pollDataAccess provides access to availability polls
   * @param presenter presents the result of the close poll use case
   */

  public ClosePollInteractor(
          PollDataAccessInterface pollDataAccess,
          ClosePollOutputBoundary presenter) {
    this.pollDataAccess = pollDataAccess;
    this.presenter = presenter;
  }

  /**
   * Confirms an option and closes the availability poll.
   *
   * @param inputData the information required to close the poll
   */
  @Override
  public void closePoll(ClosePollInputData inputData) {
    AvailabilityPoll poll = pollDataAccess.get(inputData.getPollId());

    if (poll == null) {
      throw new IllegalArgumentException("Poll not found.");
    }

    poll.confirmOption(inputData.getUser(), inputData.getSelectedOption());

    pollDataAccess.save(poll);

    ClosePollOutputData outputData =
            new ClosePollOutputData(poll.getPollId(), "Poll closed successfully!");

    presenter.prepareSuccessView(outputData);
  }
}
