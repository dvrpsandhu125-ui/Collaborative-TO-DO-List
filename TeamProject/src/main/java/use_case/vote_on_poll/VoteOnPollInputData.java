package use_case.vote_on_poll;

import entity.User;

/**
 * Stores the information required for a user to vote in an availability poll.
 */
public class VoteOnPollInputData {
  private final int pollId;
  private final int optionId;
  private final User user;

  /**
   * Creates the input data for submitting a poll vote.
   *
   * @param pollId   the identifier of the poll
   * @param optionId the identifier of the selected option
   * @param user     the user submitting the vote
   */
  public VoteOnPollInputData(int pollId, int optionId, User user) {
    this.pollId = pollId;
    this.optionId = optionId;
    this.user = user;
  }

  public int getPollId() {
    return pollId;
  }

  public int getOptionId() {
    return optionId;
  }

  public User getUser() {
    return user;
  }
}
