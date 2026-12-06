package org.example;

import data_access.InMemoryPollDataAccessObject;
import entity.Task;
import entity.User;
import interface_adapters.ViewManagerModel;
import interface_adapters.controllers.ClosePollController;
import interface_adapters.controllers.CreatePollController;
import interface_adapters.controllers.VoteOnPollController;
import interface_adapters.presenters.ClosePollPresenter;
import interface_adapters.presenters.CreatePollPresenter;
import interface_adapters.presenters.VoteOnPollPresenter;
import interface_adapters.view_models.PollViewModel;
import use_case.close_poll.ClosePollInteractor;
import use_case.create_poll.CreatePollInteractor;
import use_case.vote_on_poll.VoteOnPollInteractor;
import view.PollDashboardView;

import javax.swing.JPanel;

public class PollSetup {

    public static void addViews(JPanel views, ViewManagerModel viewManagerModel) {
        User user = new User("testUser", "password", "blue");
        Task task = new Task(1, "group1", "Project Meeting", "Discuss project progress");

        InMemoryPollDataAccessObject dataAccess = new InMemoryPollDataAccessObject();
        PollViewModel viewModel = new PollViewModel();

        CreatePollPresenter createPresenter = new CreatePollPresenter(viewModel);
        CreatePollInteractor createInteractor = new CreatePollInteractor(dataAccess, createPresenter);
        CreatePollController createController = new CreatePollController(createInteractor);

        VoteOnPollPresenter votePresenter = new VoteOnPollPresenter(viewModel);
        VoteOnPollInteractor voteInteractor = new VoteOnPollInteractor(dataAccess, votePresenter);
        VoteOnPollController voteController = new VoteOnPollController(voteInteractor);

        ClosePollPresenter closePresenter = new ClosePollPresenter(viewModel);
        ClosePollInteractor closeInteractor = new ClosePollInteractor(dataAccess, closePresenter);
        ClosePollController closeController = new ClosePollController(closeInteractor);

        PollDashboardView pollDashboard = new PollDashboardView(dataAccess, createController,
                voteController, closeController, task, user);
        views.add(pollDashboard, PollViewModel.VIEW_NAME);
    }
}