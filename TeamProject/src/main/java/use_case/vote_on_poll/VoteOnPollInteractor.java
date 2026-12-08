package use_case.vote_on_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;
import entity.PollOption;

/**
 * Implements the vote on poll use case.
 * Retrieves the selected poll and option, submits the user's vote,
 * and saves the updated poll.
 */
public class VoteOnPollInteractor implements VoteOnPollInputBoundary {
  private final PollDataAccessInterface pollDataAccess;
  private final VoteOnPollOutputBoundary presenter;

  /**
   * Creates a VoteOnPollInteractor.
   *
   * @param pollDataAccess provides access to poll data
   * @param presenter presents the result of the vote operation
   */
  public VoteOnPollInteractor(PollDataAccessInterface pollDataAccess,
                              VoteOnPollOutputBoundary presenter) {
    this.pollDataAccess = pollDataAccess;
    this.presenter = presenter;
  }

  /**
   * Processes a user's vote in an availability poll.
   *
   * @param inputData the information required to submit the vote
   */
  @Override
  public void vote(VoteOnPollInputData inputData) {
    AvailabilityPoll poll = pollDataAccess.get(inputData.getPollId());

    if (poll == null) {
      throw new IllegalArgumentException("Poll not found.");
    }

    PollOption selectedOption = null;

    for (PollOption option : poll.getOptions()) {
      if (option.getOptionId() == inputData.getOptionId()) {
        selectedOption = option;
        break;
      }
    }

    if (selectedOption == null) {
      throw new IllegalArgumentException("Poll Option not found.");
    }

    poll.submitVote(inputData.getUser(), selectedOption);

    pollDataAccess.save(poll);

    VoteOnPollOutputData outputData =
            new VoteOnPollOutputData(poll.getPollId(), "Vote submitted successfully!");

    presenter.prepareSuccessView(outputData);

  }
}
