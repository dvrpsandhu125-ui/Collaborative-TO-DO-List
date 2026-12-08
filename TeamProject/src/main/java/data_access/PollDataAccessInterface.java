package data_access;

import entity.AvailabilityPoll;
import java.util.List;

/**
 * Defines the operations required to save, retrieve, and manage availability polls.
 */
public interface PollDataAccessInterface {

  /**
   * Generates a unique poll identifier.
   *
   * @return a newly generated unique poll identifier
   */
  int generatePollId();

  /**
   * Saves an availability poll.
   *
   * @param poll the poll to save
   */
  void save(AvailabilityPoll poll);

  /**
   * Retrieves a poll using its identifier.
   *
   * @param pollId the identifier of the poll
   * @return the requested poll, or null if it cannot be found
   */
  AvailabilityPoll get(int pollId);

  /**
   * Retrieves all stored availability polls.
   *
   * @return a list containing all stored availability polls
   */
  List<AvailabilityPoll> getAll();
}