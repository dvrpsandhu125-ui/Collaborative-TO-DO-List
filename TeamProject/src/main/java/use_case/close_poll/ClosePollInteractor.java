package use_case.close_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;

public class ClosePollInteractor implements ClosePollInputBoundary {
    private final PollDataAccessInterface pollDataAccess;
    private final ClosePollOutputBoundary presenter;

    public ClosePollInteractor(PollDataAccessInterface pollDataAccess, ClosePollOutputBoundary presenter){
        this.pollDataAccess= pollDataAccess;
        this.presenter= presenter;
    }

    @Override
    public void closePoll(ClosePollInputData inputData){
        AvailabilityPoll poll= pollDataAccess.get(inputData.getPollId());

        if (poll == null){
            throw new IllegalArgumentException("Poll not found.");
        }

        poll.confirmOption(inputData.getUser(), inputData.getSelectedOption());

        pollDataAccess.save(poll);

        ClosePollOutputData outputData= new ClosePollOutputData(poll.getPollId(), "Poll closed successfully!");

        presenter.prepareSuccessView(outputData);
    }
}
