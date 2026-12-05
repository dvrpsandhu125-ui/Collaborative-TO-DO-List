package interface_adapters.controllers;

import use_case.create_poll.CreatePollInputBoundary;
import use_case.create_poll.CreatePollInputData;

import entity.Task;
import entity.User;

import java.time.LocalDateTime;
import java.util.List;

public class CreatePollController {
    private final CreatePollInputBoundary interactor;

    public CreatePollController(CreatePollInputBoundary interactor){
        this.interactor= interactor;
    }

    public void createPoll( String title, Task task, User creator, List<LocalDateTime> options) {

        if (title == null || title.trim().isEmpty()){
            title = "";
        }

        CreatePollInputData inputData= new CreatePollInputData(title, task, creator, options);
        interactor.createPoll(inputData);
    }
}
