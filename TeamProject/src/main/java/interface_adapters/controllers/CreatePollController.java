package interface_adapters.controllers;

import use_case.create_poll.CreatePollInputBoundary;
import use_case.create_poll.CreatePollInputData;

import entity.Task;
import entity.User;

import java.time.LocalDateTime;
import java.util.List;

public class CreatePollController {
    private final CreatePollInputBoundary interactor;
    private static int nextPollId = 1;

    public CreatePollController(CreatePollInputBoundary interactor){
        this.interactor= interactor;
    }

    public void createPoll( String title, Task task, User creator, List<LocalDateTime> options) {
        int pollId = nextPollId++;

        if (title == null || title.trim().isEmpty()){
            title = "Poll #" + pollId;
        }

        CreatePollInputData inputData= new CreatePollInputData(pollId, title, task, creator, options);
        interactor.createPoll(inputData);
    }
}
