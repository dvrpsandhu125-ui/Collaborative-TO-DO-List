package entity;

import java.time.LocalDateTime;

/**
 * Represents a possible date and time that users can select in an availability poll.
 */
public class PollOption {
  private final int optionId;
  private final LocalDateTime dateTime;

  /**
   * Creates a poll option.
   *
   * @param optionId the unique identifier of the option
   * @param dateTime the proposed date and time
   */
  public PollOption(int optionId, LocalDateTime dateTime) {
    if (dateTime == null) {
      throw new IllegalArgumentException("Date and time cannot be empty");
    }

    this.optionId = optionId;
    this.dateTime = dateTime;
  }

  /**
   * Retrieves the poll option identifier.
   *
   * @return the unique identifier of this option
   */
  public int getOptionId() {
    return optionId;
  }

  /**
   * Retrieves the proposed date and time of this option.
   *
   * @return the proposed date and time
   */

  public LocalDateTime getDateTime() {
    return dateTime;
  }
}