package interface_adapters.controllers;

import entity.Task;
import use_case.close_poll.ClosePollInputBoundary;
import use_case.close_poll.ClosePollInputData;

import entity.PollOption;
import entity.User;
import use_case.create_poll.CreatePollInputBoundary;
import use_case.create_poll.CreatePollInputData;


public class ClosePollController {
    private final ClosePollInputBoundary interactor;

    public ClosePollController(ClosePollInputBoundary interactor){
        this.interactor= interactor;
    }

    public void closePoll(int pollId, User user, PollOption selectedOption) {
        ClosePollInputData inputData= new ClosePollInputData(pollId, user, selectedOption);
        interactor.closePoll(inputData);
    }
}
