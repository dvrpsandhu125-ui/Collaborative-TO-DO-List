package data_access;

import entity.AvailabilityPoll;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores availability polls in memory.
 *
 * <p>Polls are stored during the current application session and are not
 * permanently saved when the application closes.
 */
public class InMemoryPollDataAccessObject implements PollDataAccessInterface {
  private final Map<Integer, AvailabilityPoll> polls = new HashMap<>();
  private int nextPollId = 1;


  /**
   * Generates the next available poll identifier.
   *
   * @return the next available poll identifier
   */
  @Override
  public int generatePollId() {
    while (polls.containsKey(nextPollId)) {
      nextPollId++;
    }
    return nextPollId++;
  }

  /**
   * Retrieves a poll by its identifier.
   *
   * @param pollId the identifier of the poll
   * @return the matching poll, or null if it does not exist
   */
  @Override
  public AvailabilityPoll get(int pollId) {
    return polls.get(pollId);
  }

  /**
   * Saves a poll in the in-memory data store.
   *
   * @param poll the poll to save
   */
  @Override
  public void save(AvailabilityPoll poll) {
    polls.put(poll.getPollId(), poll);
  }

  /**
   * Retrieves all stored availability polls.
   *
   * @return a list containing all availability polls
   */
  @Override
  public List<AvailabilityPoll> getAll() {
    return new ArrayList<>(polls.values());
  }
}