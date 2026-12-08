package interface_adapters.poll.presenters;

import java.util.List;

/**
 * Stores the state displayed by the availability poll views.
 * Provides information about the current poll and messages
 * that should be displayed to the user.
 */
public class PollViewModel {

  private int pollId;
  private String title;
  private List<String> options;
  private String message;
  private boolean success;

  /**
   * Returns the identifier of the current poll.
   *
   * @return the current poll ID
   */
  public int getPollId() {
    return pollId;
  }

  /**
   * Updates the identifier of the current poll.
   *
   * @param poll the ID of the poll to display
   */
  public void setPollId(int poll) {
    this.pollId = poll;
  }

  /**
   * Returns the title of the current poll.
   *
   * @return the current poll title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Updates the title of the current poll.
   *
   * @param title the title to display
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * Returns the proposed options for the current poll.
   *
   * @return the list of poll options
   */
  public List<String> getOptions() {
    return options;
  }

  /**
   * Updates the proposed options for the current poll.
   *
   * @param options the list of options to display
   */
  public void setOptions(List<String> options) {
    this.options = options;
  }

  /**
   * Returns the current status or feedback message.
   *
   * @return the message displayed to the user
   */
  public String getMessage() {
    return message;
  }

  /**
   * Updates the message displayed to the user.
   *
   * @param message the message to display
   */
  public void setMessage(String message) {
    this.message = message;
  }

  /**
   * Returns whether the most recent poll operation was successful.
   *
   * @return true if the operation was successful, otherwise false
   */
  public boolean isSuccess() {
    return success;
  }

  /**
   * Updates the success status of the most recent poll operation.
   *
   * @param success whether the operation was successful
   */
  public void setSuccess(boolean success) {
    this.success = success;
  }
}