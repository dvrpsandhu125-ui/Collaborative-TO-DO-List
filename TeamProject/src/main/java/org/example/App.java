package org.example;

import entity.Task;
import entity.User;

import data_access.InMemoryPollDataAccessObject;

import interface_adapters.view_models.PollViewModel;
import interface_adapters.presenters.CreatePollPresenter;
import interface_adapters.controllers.CreatePollController;

import interface_adapters.presenters.VoteOnPollPresenter;
import interface_adapters.controllers.VoteOnPollController;
import use_case.vote_on_poll.VoteOnPollInteractor;

import interface_adapters.presenters.ClosePollPresenter;
import interface_adapters.controllers.ClosePollController;
import use_case.close_poll.ClosePollInteractor;

import use_case.create_poll.CreatePollInteractor;

import view.CreatePollView;
import view.PollDashboardView;

import entity.UserFactory;

import javax.swing.*;


public class App 
{
    public static void main( String[] args )
    {
        SwingUtilities.invokeLater(() -> {

            UserFactory userFactory= new UserFactory();
            User user = new User("testUser", "password", "blue");
            Task task = new Task(1, "group1", "Project Meeting", "Discuss project progress");

            InMemoryPollDataAccessObject dataAccess = new InMemoryPollDataAccessObject();

            PollViewModel viewModel = new PollViewModel();

            CreatePollPresenter presenter = new CreatePollPresenter(viewModel);

            CreatePollInteractor interactor = new CreatePollInteractor(dataAccess, presenter);

            CreatePollController controller = new CreatePollController(interactor);

            VoteOnPollPresenter votePresenter = new VoteOnPollPresenter(viewModel);

            VoteOnPollInteractor voteInteractor = new VoteOnPollInteractor(dataAccess, votePresenter);

            VoteOnPollController voteController = new VoteOnPollController(voteInteractor);

            ClosePollPresenter closePollPresenter= new ClosePollPresenter(viewModel);

            ClosePollInteractor closePollInteractor = new ClosePollInteractor(dataAccess, closePollPresenter);

            ClosePollController closePollController= new ClosePollController(closePollInteractor);

            CreatePollView view = new CreatePollView(controller, task, user, () -> {});

            PollDashboardView dashboard = new PollDashboardView(dataAccess, controller, voteController,
                    closePollController, task, user);

            JFrame frame = new JFrame("Availability Poll Dashboard");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 400);
            frame.setLocationRelativeTo(null);
            frame.add(dashboard);
            frame.setVisible(true);
        });
    }
}
