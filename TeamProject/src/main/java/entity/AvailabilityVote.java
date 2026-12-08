package entity;

/**
 * Represents a user's vote for a particular poll option.
 */
public class AvailabilityVote {
  private final User user;
  private final PollOption option;

  /**
   * Creates a vote for a poll option.
   *
   * @param user   the user who submitted the vote
   * @param option the option selected by the user
   */
  public AvailabilityVote(User user, PollOption option) {
    if (user == null || option == null) {
      throw new IllegalArgumentException("User and option cannot be null");
    }

    this.user = user;
    this.option = option;
  }

  /**
   * Retrieves the user who submitted the vote.
   *
   * @return the user who submitted this vote
   */
  public User getUser() {
    return user;
  }

  /**
   * Retrieves the selected poll option.
   *
   * @return the option selected by this vote
   */
  public PollOption getOption() {
    return option;
  }
}