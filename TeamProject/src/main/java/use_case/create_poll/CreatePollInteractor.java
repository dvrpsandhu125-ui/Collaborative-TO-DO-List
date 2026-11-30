package use_case.create_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;
import entity.PollOption;
import java.time.LocalDateTime;

public class CreatePollInteractor implements CreatePollInputBoundary {
    private final PollDataAccessInterface pollDataAccess;
    private final CreatePollOutputBoundary presenter;

    public CreatePollInteractor(PollDataAccessInterface pollDataAccess, CreatePollOutputBoundary presenter){
        this.pollDataAccess = pollDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void createPoll(CreatePollInputData inputData) {
        if (inputData.getOptions() == null || inputData.getOptions().size() < 2){
            throw new IllegalArgumentException("A poll must have at least two options.");
        }

        AvailabilityPoll poll = new AvailabilityPoll(inputData.getPollId(), inputData.getTitle(), inputData.getTask(), inputData.getCreator());

        int optionId = 1;

        for (LocalDateTime dateTime: inputData.getOptions()) {
            if (dateTime == null || !dateTime.isAfter(LocalDateTime.now())){
                throw new IllegalArgumentException("Date and time must be in the future.");
            }
            PollOption option = new PollOption(optionId, dateTime);
            poll.addOption(option);
            optionId++;
        }

        pollDataAccess.save(poll);

        CreatePollOutputData outputData = new CreatePollOutputData(poll.getPollId(), poll);

        presenter.prepareSuccessView(outputData);
    }
}
