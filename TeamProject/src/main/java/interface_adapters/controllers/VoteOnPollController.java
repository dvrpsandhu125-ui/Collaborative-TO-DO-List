package interface_adapters.controllers;

import entity.User;
import use_case.vote_on_poll.VoteOnPollInputBoundary;
import use_case.vote_on_poll.VoteOnPollInputData;

public class VoteOnPollController {
    private final VoteOnPollInputBoundary interactor;

    public VoteOnPollController(VoteOnPollInputBoundary interactor){
        this.interactor= interactor;
    }

    public void vote(int pollId, int optionId, User user){
        VoteOnPollInputData inputData= new VoteOnPollInputData(pollId, optionId, user);

        interactor.vote(inputData);
    }
}

