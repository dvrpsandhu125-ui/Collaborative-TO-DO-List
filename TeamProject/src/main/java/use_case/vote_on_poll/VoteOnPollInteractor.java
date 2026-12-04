package use_case.vote_on_poll;

import data_access.PollDataAccessInterface;
import entity.AvailabilityPoll;
import entity.PollOption;

public class VoteOnPollInteractor implements VoteOnPollInputBoundary {
    private final PollDataAccessInterface pollDataAccess;
    private final VoteOnPollOutputBoundary presenter;

    public VoteOnPollInteractor(PollDataAccessInterface pollDataAccess, VoteOnPollOutputBoundary presenter){
        this.pollDataAccess= pollDataAccess;
        this.presenter= presenter;
    }

    @Override
    public void vote(VoteOnPollInputData inputData) {
        AvailabilityPoll poll= pollDataAccess.get(inputData.getPollId());

        if (poll == null){
            throw new IllegalArgumentException("Poll not found.");
        }

        PollOption selectedOption = null;

        for (PollOption option : poll.getOptions()) {
            if (option.getOptionId() == inputData.getOptionId()) {
                selectedOption = option;
                break;
            }
        }

        if (selectedOption == null) {
            throw new IllegalArgumentException("Poll Option not found.");
        }

        poll.submitVote(inputData.getUser(), selectedOption);

        pollDataAccess.save(poll);

        VoteOnPollOutputData outputData= new VoteOnPollOutputData(poll.getPollId(), "Vote submitted successfully!");

        presenter.prepareSuccessView(outputData);

    }
}
