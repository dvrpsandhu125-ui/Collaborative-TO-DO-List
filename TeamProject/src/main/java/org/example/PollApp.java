package org.example;

import entity.Task;
import entity.User;

import data_access.InMemoryPollDataAccessObject;

import interface_adapters.poll.presenters.PollViewModel;
import interface_adapters.poll.presenters.CreatePollPresenter;
import interface_adapters.poll.presenters.CreatePollController;

import interface_adapters.poll.presenters.VoteOnPollPresenter;
import interface_adapters.poll.presenters.VoteOnPollController;
import use_case.vote_on_poll.VoteOnPollInteractor;

import interface_adapters.poll.presenters.ClosePollPresenter;
import interface_adapters.poll.presenters.ClosePollController;
import use_case.close_poll.ClosePollInteractor;

import use_case.create_poll.CreatePollInteractor;

import view.PollDashboardView;

import entity.UserFactory;

import javax.swing.*;


public class PollApp {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {

      UserFactory userFactory = new UserFactory();
      User user = userFactory.create("testUser", "password");
      Task task = new Task(1, "group1", "Project Meeting", "Discuss project progress");

      InMemoryPollDataAccessObject dataAccess = new InMemoryPollDataAccessObject();

      PollViewModel viewModel = new PollViewModel();

      CreatePollPresenter presenter = new CreatePollPresenter(viewModel);

      CreatePollInteractor interactor = new CreatePollInteractor(dataAccess, presenter);

      CreatePollController controller = new CreatePollController(interactor);

      VoteOnPollPresenter votePresenter = new VoteOnPollPresenter(viewModel);

      VoteOnPollInteractor voteInteractor = new VoteOnPollInteractor(dataAccess, votePresenter);

      VoteOnPollController voteController = new VoteOnPollController(voteInteractor);

      ClosePollPresenter closePollPresenter = new ClosePollPresenter(viewModel);

      ClosePollInteractor closePollInteractor = new ClosePollInteractor(dataAccess, closePollPresenter);

      ClosePollController closePollController = new ClosePollController(closePollInteractor);

      PollDashboardView dashboard = new PollDashboardView(dataAccess, controller, voteController,
          closePollController, task, user, viewModel);

      JFrame frame = new JFrame("Availability Poll Dashboard");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setSize(500, 400);
      frame.setLocationRelativeTo(null);
      frame.add(dashboard);
      frame.setVisible(true);
    });
  }
}