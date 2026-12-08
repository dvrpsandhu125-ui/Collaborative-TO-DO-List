package org.example;

import data_access.InMemoryPollDataAccessObject;
import entity.Task;
import entity.User;
import entity.UserFactory;
import interface_adapters.poll.presenters.ClosePollController;
import interface_adapters.poll.presenters.ClosePollPresenter;
import interface_adapters.poll.presenters.CreatePollController;
import interface_adapters.poll.presenters.CreatePollPresenter;
import interface_adapters.poll.presenters.PollViewModel;
import interface_adapters.poll.presenters.VoteOnPollController;
import interface_adapters.poll.presenters.VoteOnPollPresenter;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import use_case.close_poll.ClosePollInteractor;
import use_case.create_poll.CreatePollInteractor;
import use_case.vote_on_poll.VoteOnPollInteractor;
import view.PollDashboardView;

/**
 * Provides a standalone application for testing availability poll functionality.
 */
public class PollApp {

  /**
   * Initializes the poll use cases and launches the availability poll dashboard.
   *
   * @param args the command-line arguments
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {

      UserFactory userFactory = new UserFactory();
      User user = userFactory.create("testUser", "password");
      Task task = new Task(1, "group1", "Project Meeting",
          "Discuss project progress");

      InMemoryPollDataAccessObject dataAccess = new InMemoryPollDataAccessObject();

      PollViewModel viewModel = new PollViewModel();

      CreatePollPresenter presenter = new CreatePollPresenter(viewModel);

      CreatePollInteractor interactor = new CreatePollInteractor(dataAccess, presenter);

      CreatePollController controller = new CreatePollController(interactor);

      VoteOnPollPresenter votePresenter = new VoteOnPollPresenter(viewModel);

      VoteOnPollInteractor voteInteractor = new VoteOnPollInteractor(dataAccess, votePresenter);

      VoteOnPollController voteController = new VoteOnPollController(voteInteractor);

      ClosePollPresenter closePollPresenter = new ClosePollPresenter(viewModel);

      ClosePollInteractor closePollInteractor =
          new ClosePollInteractor(dataAccess, closePollPresenter);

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
