package entity;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a poll to determine availability associated with a task.
 *
 * <p>A poll is created by a user and contains multiple date and time options
 * that other users can vote on. Each user can submit one vote, and submitting
 * another vote replaces their previous vote.
 *
 * <p>The poll creator can confirm one of the available options to close the poll.
 * The confirmed date and time is then assigned to the task.
 */

public class AvailabilityPoll {
  private final int pollId;
  private final Task task;
  private final User creator;
  private final List<PollOption> options;
  private boolean closed;
  private final List<AvailabilityVote> votes;
  private PollOption confirmedOption;
  private final String title;

  /**
   * Creates a new availability poll.
   *
   * @param pollId  the unique identifier of the poll
   * @param title   the title of the poll
   * @param task    the task associated with the poll
   * @param creator the user who created the poll
   * @throws IllegalArgumentException if the task or creator is null
   */
  public AvailabilityPoll(int pollId, String title, Task task, User creator) {
    if (task == null || creator == null) {
      throw new IllegalArgumentException("Task and creator cannot be Null.");
    }

    this.pollId = pollId;
    this.title = title;
    this.task = task;
    this.creator = creator;
    this.options = new ArrayList<>();
    this.closed = false;
    this.votes = new ArrayList<>();
    this.confirmedOption = null;
  }

  /**
   * Retrieves the poll identifier.
   *
   * @return the unique identifier of this poll
   */
  public int getPollId() {
    return pollId;
  }

  /**
   * Retrieves the poll title.
   *
   * @return the title of this poll
   */
  public String getTitle() {
    return title;
  }

  /**
   * Retrieves the associated task.
   *
   * @return the task associated with this poll
   */
  public Task getTask() {
    return task;
  }

  /**
   * Retrieves the poll creator.
   *
   * @return the user who created this poll
   */
  public User getCreator() {
    return creator;
  }

  /**
   * Retrieves the poll creator.
   *
   * @return the user who created this poll
   */
  public List<PollOption> getOptions() {
    return new ArrayList<>(options);
  }

  public boolean isClosed() {
    return closed;
  }

  public PollOption getConfirmedOption() {
    return confirmedOption;
  }

  /**
   * Adds a new date and time option to the poll.
   *
   * @param option the option to add
   */
  public void addOption(PollOption option) {
    if (closed) {
      throw new IllegalStateException("Poll is closed.");
    }

    if (option == null) {
      throw new IllegalArgumentException("Option cannot be null.");
    }

    options.add(option);
  }

  /**
   * Closes the poll after validating the requesting user.
   *
   * @param user the user requesting to close the poll
   */
  public void closePoll(User user) {
    validateCanClose(user);
    closed = true;
  }

  private void validateCanClose(User user) {
    if (user == null) {
      throw new IllegalArgumentException("User cannot be Null.");
    }

    if (!creator.getName().equals(user.getName())) {
      throw new IllegalArgumentException("Only the poll creator can close the poll.");
    }

    if (options.size() < 2) {
      throw new IllegalArgumentException("A poll must have at least two options.");
    }
  }

  /**
   * Confirms a poll option, schedules the associated task, and closes the poll.
   *
   * @param user the user confirming the option
   * @param selectedOption the option selected for confirmation
   */
  public void confirmOption(User user, PollOption selectedOption) {
    if (closed) {
      throw new IllegalStateException("Poll is already closed.");
    }

    if (user == null || selectedOption == null) {
      throw new IllegalArgumentException("Selected option and user cannot be null.");
    }

    if (!creator.getName().equals(user.getName())) {
      throw new IllegalArgumentException("Only the poll creator can confirm an option.");
    }

    if (!options.contains(selectedOption)) {
      throw new IllegalArgumentException("Selected Option does not belong to this poll.");
    }

    validateCanClose(user);

    confirmedOption = selectedOption;
    task.setScheduledDateTime(selectedOption.getDateTime());
    closed = true;
  }

  /**
   * Submits a vote for an option.
   *
   * <p>If the user has already voted, their previous vote is replaced.
   *
   * @param user the user submitting the vote
   * @param option the selected option
   */
  public void submitVote(User user, PollOption option) {
    if (closed) {
      throw new IllegalStateException("Poll is closed.");
    }

    if (user == null || option == null) {
      throw new IllegalArgumentException("Option and user cannot be null.");
    }

    if (!options.contains(option)) {
      throw new IllegalArgumentException("Option does not belong to this poll");
    }

    votes.removeIf(vote ->
        vote.getUser().getName().equals(user.getName())
    );

    votes.add(new AvailabilityVote(user, option));
  }

  /**
   * Retrieves the option selected by a user.
   *
   * @param user the user whose vote is requested
   * @return the selected option, or null if the user has not voted
   */
  public PollOption getUserVote(User user) {
    for (AvailabilityVote vote : votes) {
      if (vote.getUser().getName().equals(user.getName())) {
        return vote.getOption();
      }
    }
    return null;
  }

  /**
   * Counts the votes submitted for a specified poll option.
   *
   * @param option the poll option whose votes are counted
   * @return the number of votes for the option
   * @throws IllegalArgumentException if the option is null or does not belong to the poll
   */
  public int getVoteCount(PollOption option) {
    if (option == null || !options.contains(option)) {
      throw new IllegalArgumentException("Invalid poll option");
    }

    int count = 0;

    for (AvailabilityVote vote : votes) {
      if (vote.getOption().getOptionId() == option.getOptionId()) {
        count++;
      }
    }
    return count;
  }

  public List<AvailabilityVote> getVotes() {
    return new ArrayList<>(votes);
  }
}