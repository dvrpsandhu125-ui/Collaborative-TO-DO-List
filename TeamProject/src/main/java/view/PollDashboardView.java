package view;

import data_access.PollDataAccessInterface;
import interface_adapters.controllers.CreatePollController;
import interface_adapters.controllers.VoteOnPollController;
import interface_adapters.controllers.ClosePollController;
import interface_adapters.view_models.PollViewModel;
import view.CreatePollView;
import view.PollView;
import entity.AvailabilityPoll;
import entity.Task;
import entity.User;

import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Displays the availability polls available to the user.
 * Allows users to view existing polls and access the actions
 * for creating, voting in, or closing a poll.
 */

public class PollDashboardView extends JPanel {
  private final PollDataAccessInterface dataAccess;
  private final DefaultListModel<String> pollListModel;
  private final JList<String> pollList;
  private final CreatePollController createPollController;
  private final VoteOnPollController voteController;
  private final ClosePollController closePollController;
  private final Task task;
  private final User creator;
  private final PollViewModel viewModel;

  private List<AvailabilityPoll> polls;

  public PollDashboardView(PollDataAccessInterface dataAccess, CreatePollController createPollController,
                           VoteOnPollController voteController, ClosePollController closePollController,
                           Task task, User creator, PollViewModel viewModel) {
    this.dataAccess = dataAccess;
    this.createPollController = createPollController;
    this.voteController = voteController;
    this.closePollController = closePollController;
    this.task = task;
    this.creator = creator;
    this.viewModel = viewModel;

    setLayout(new BorderLayout(10, 10));

    JLabel heading = new JLabel("My Availability Polls");
    heading.setFont(new Font("Tahoma", Font.BOLD, 20));

    pollListModel = new DefaultListModel<>();
    pollList = new JList<>(pollListModel);

    JButton refreshButton = new JButton("Refresh");
    JButton createPollButton = new JButton("Create Poll");
    JButton closePollButton = new JButton("Close Selected Poll");
    JButton backButton = new JButton("Back");

<<<<<<< HEAD
        createPollButton.addActionListener(e -> {
            JFrame frame = new JFrame("Create Availability Poll");
            frame.setContentPane(new Gradient(new java.awt.BorderLayout()));
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(450, 400);
            frame.setLocationRelativeTo(this);
=======
    createPollButton.addActionListener(e -> {
      JFrame frame = new JFrame("Create Availability Poll");
      frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      frame.setSize(450, 400);
      frame.setLocationRelativeTo(this);
>>>>>>> origin/main

      CreatePollView createPollView = new CreatePollView(createPollController, task, creator,
          this::refreshPolls, viewModel);

<<<<<<< HEAD
            UIStyle.applyTo(createPollView);
            frame.add(createPollView);
            frame.setVisible(true);
        });
=======
      frame.add(createPollView);
      frame.setVisible(true);
    });
>>>>>>> origin/main

    closePollButton.addActionListener(e -> {
      int selectedIndex = pollList.getSelectedIndex();

      if (selectedIndex == -1) {
        JOptionPane.showMessageDialog(this, "Please select a poll first.");
        return;
      }

      AvailabilityPoll selectedPoll = polls.get(selectedIndex);

      if (selectedPoll.isClosed()) {
        JOptionPane.showMessageDialog(this, "This poll is already closed.");
        return;
      }

      if (!selectedPoll.getCreator().getName().equals(creator.getName())) {
        JOptionPane.showMessageDialog(this, "Only the poll creator can close this poll.");
        return;
      }

<<<<<<< HEAD
            JFrame closeFrame = new JFrame("Close Poll");
            closeFrame.setContentPane(new Gradient(new java.awt.BorderLayout()));
            closeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            closeFrame.setSize(400, 200);
            closeFrame.setLocationRelativeTo(this);

            ClosePollView closePollView = new ClosePollView(selectedPoll, creator, closePollController, this::refreshPolls);
            UIStyle.applyTo(closePollView);
            closeFrame.add(closePollView);
=======
      JFrame closeFrame = new JFrame("Close Poll");
      closeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      closeFrame.setSize(400, 200);
      closeFrame.setLocationRelativeTo(this);

      closeFrame.add(new ClosePollView(selectedPoll, creator, closePollController, this::refreshPolls));
>>>>>>> origin/main

      closeFrame.setVisible(true);
    });
    backButton.addActionListener(e -> {
      Window window = SwingUtilities.getWindowAncestor(this);

      if (window != null) {
        window.dispose();
      }
    });

    add(heading, BorderLayout.NORTH);
    add(new JScrollPane(pollList), BorderLayout.CENTER);
    JPanel buttons = new JPanel();
    buttons.add(refreshButton);
    buttons.add(createPollButton);
    buttons.add(closePollButton);
    buttons.add(backButton);

    add(buttons, BorderLayout.SOUTH);

    refreshButton.addActionListener(e -> refreshPolls());

    refreshPolls();

    pollList.addMouseListener(new java.awt.event.MouseAdapter() {
      @Override
      public void mouseClicked(java.awt.event.MouseEvent e) {

        if (e.getClickCount() == 2) {

          int selectedIndex = pollList.getSelectedIndex();

          if (selectedIndex == -1) {
            return;
          }

          AvailabilityPoll selectedPoll = polls.get(selectedIndex);

<<<<<<< HEAD
                    JFrame frame = new JFrame(selectedPoll.getTitle());
                    frame.setContentPane(new Gradient(new java.awt.BorderLayout()));
                    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    frame.setSize(450, 400);
                    frame.setLocationRelativeTo(null);
                    UIStyle.applyTo(pollView);
                    frame.add(pollView);
                    frame.setVisible(true);
                }
            }
        });
    }
    /**
     * Refreshes the displayed list of availability polls.
     */
    private void refreshPolls() {
        pollListModel.clear();
        polls= dataAccess.getAll();
=======
          PollView pollView =
              new PollView(selectedPoll, creator, voteController);
>>>>>>> origin/main

          JFrame frame = new JFrame(selectedPoll.getTitle());
          frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
          frame.setSize(450, 400);
          frame.setLocationRelativeTo(null);
          frame.add(pollView);
          frame.setVisible(true);
        }
      }
    });
  }

  /**
   * Refreshes the displayed list of availability polls.
   */
  private void refreshPolls() {
    pollListModel.clear();
    polls = dataAccess.getAll();

    List<AvailabilityPoll> taskPolls = new ArrayList<>();

    for (AvailabilityPoll poll : polls) {
      if (poll.getTask().getTask_id() == task.getTask_id()) {
        taskPolls.add(poll);
      }
    }
    polls = taskPolls;

    for (AvailabilityPoll poll : polls) {
      String status = poll.isClosed() ? "Closed" : "Open";
      String display = poll.getTitle() + " | Poll #" + poll.getPollId() + " | " + status;
      pollListModel.addElement(display);
    }
  }
}
