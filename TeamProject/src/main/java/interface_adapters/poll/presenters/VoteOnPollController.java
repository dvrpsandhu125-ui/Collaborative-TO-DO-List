package interface_adapters.poll.presenters;

import entity.User;
import use_case.vote_on_poll.VoteOnPollInputBoundary;
import use_case.vote_on_poll.VoteOnPollInputData;

/**
 * Receives vote requests from the view and passes them to the vote use case.
 */
public class VoteOnPollController {
  private final VoteOnPollInputBoundary interactor;

  /**
   * Creates a VoteOnPollController.
   *
   * @param interactor the interactor that handles the vote operation
   */
  public VoteOnPollController(VoteOnPollInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Submits the user's selected option as their vote.
   *
   * @param pollId   the identifier of the poll
   * @param optionId the identifier of the selected option
   * @param user     the user submitting the vote
   */
  public void vote(int pollId, int optionId, User user) {
    VoteOnPollInputData inputData = new VoteOnPollInputData(pollId, optionId, user);

    interactor.vote(inputData);
  }
}