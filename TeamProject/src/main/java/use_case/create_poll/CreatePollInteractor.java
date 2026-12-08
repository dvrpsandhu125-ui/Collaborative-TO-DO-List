package use_case.create_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;
import entity.PollOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements the create poll use case.
 * Validates the supplied poll information, creates an availability poll,
 * saves it through the data access interface, and informs the presenter
 * of the result.
 */
public class CreatePollInteractor implements CreatePollInputBoundary {
  private final PollDataAccessInterface pollDataAccess;
  private final CreatePollOutputBoundary presenter;

  /**
   * Creates a CreatePollInteractor.
   *
   * @param pollDataAccess provides access to poll data
   * @param presenter presents the result of the create poll use case
   */
  public CreatePollInteractor(
          PollDataAccessInterface pollDataAccess,
          CreatePollOutputBoundary presenter) {
    this.pollDataAccess = pollDataAccess;
    this.presenter = presenter;
  }

  /**
   * Creates and saves a new availability poll.
   * Validates the proposed options and ensures that the poll contains
   * acceptable future date and time options before saving it.
   *
   * @param inputData the information required to create the poll
   */
  @Override
  public void createPoll(CreatePollInputData inputData) {
    try {
      List<LocalDateTime> options = inputData.getOptions();
      if (inputData.getOptions() == null || inputData.getOptions().size() < 2) {
        throw new IllegalArgumentException("A poll must have at least two options.");
      }

      for (LocalDateTime dateTime : options) {
        if (dateTime == null || !dateTime.isAfter(LocalDateTime.now())) {
          throw new IllegalArgumentException("Date and time must be in the future.");
        }
      }

      int pollId = pollDataAccess.generatePollId();

      String title = inputData.getTitle();

      if (title == null || title.trim().isEmpty()) {
        title = "Poll #" + pollId;
      }

      AvailabilityPoll poll = new AvailabilityPoll(
              pollId,
              title,
              inputData.getTask(),
              inputData.getCreator());

      int optionId = 1;

      for (LocalDateTime dateTime : options) {
        PollOption option = new PollOption(optionId, dateTime);
        poll.addOption(option);
        optionId++;
      }

      pollDataAccess.save(poll);

      List<String> optionStrings = new ArrayList<>();

      for (PollOption option : poll.getOptions()) {
        optionStrings.add(option.getDateTime().toString());
      }

      CreatePollOutputData outputData = new CreatePollOutputData(
              poll.getPollId(),
              poll.getTitle(),
              optionStrings);

      presenter.prepareSuccessView(outputData);

    } catch (IllegalArgumentException e) {
      presenter.prepareFailView(e.getMessage());
    }
  }
}
