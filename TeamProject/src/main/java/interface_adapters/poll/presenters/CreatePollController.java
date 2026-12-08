package interface_adapters.poll.presenters;

import entity.Task;
import entity.User;
import java.time.LocalDateTime;
import java.util.List;
import use_case.create_poll.CreatePollInputBoundary;
import use_case.create_poll.CreatePollInputData;

/**
 * Receives create poll requests from the view and passes them
 * to the create poll use case.
 */
public class CreatePollController {
  private final CreatePollInputBoundary interactor;

  /**
   * Creates a CreatePollController.
   *
   * @param interactor the interactor that handles the create poll operation
   */
  public CreatePollController(CreatePollInputBoundary interactor) {
    this.interactor = interactor;
  }

  /**
   * Collects the information entered by the user and requests
   * the creation of an availability poll.
   *
   * @param title   the title entered for the poll
   * @param task    the task associated with the poll
   * @param creator the user creating the poll
   * @param options the proposed date and time options
   */
  public void createPoll(String title, Task task, User creator, List<LocalDateTime> options) {

    if (title == null || title.trim().isEmpty()) {
      title = "";
    }

    CreatePollInputData inputData = new CreatePollInputData(title, task, creator, options);
    interactor.createPoll(inputData);
  }
}