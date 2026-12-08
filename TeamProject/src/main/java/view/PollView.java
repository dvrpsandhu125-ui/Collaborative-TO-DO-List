package view;

import entity.AvailabilityPoll;
import entity.PollOption;
import entity.User;
import interface_adapters.poll.presenters.VoteOnPollController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;

/**
 * Displays the details of an availability poll.
 *
 * <p>Shows the available options and vote counts and allows users
 * to submit a vote when the poll is open.
 */
public class PollView extends JPanel {
  private final AvailabilityPoll poll;
  private final User user;
  private final VoteOnPollController controller;

  private final JPanel optionsPanel;
  private final ButtonGroup buttonGroup;

  /**
   * Constructs the poll view and initializes its voting components.
   *
   * @param poll the availability poll to display
   * @param user the current user participating in the poll
   * @param controller the controller responsible for submitting votes
   */
  public PollView(AvailabilityPoll poll, User user, VoteOnPollController controller) {
    this.poll = poll;
    this.user = user;
    this.controller = controller;

    setLayout(new BorderLayout());

    optionsPanel = new JPanel();
    optionsPanel.setLayout(new GridLayout(0, 1));

    buttonGroup = new ButtonGroup();

    JPanel headerPanel = new JPanel();
    headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

    JLabel title = new JLabel("Availability Poll");
    headerPanel.add(title);

    if (poll.isClosed() && poll.getConfirmedOption() != null) {
      JLabel confirmedLabel = new JLabel(
              "Confirmed Date & Time: "
                  +
                      poll.getConfirmedOption().getDateTime().toString()
      );

      confirmedLabel.setForeground(new Color(0, 128, 0));
      confirmedLabel.setFont(new Font("Arial", Font.BOLD, 16));

      headerPanel.add(confirmedLabel);
    }

    add(headerPanel, BorderLayout.NORTH);

    PollOption previousVote = poll.getUserVote(user);
    for (PollOption option : poll.getOptions()) {
      JRadioButton radioButton = new JRadioButton(option.getDateTime().toString()
          + "- Votes: " + poll.getVoteCount(option));

      radioButton.setActionCommand(String.valueOf(option.getOptionId()));

      if (previousVote != null && previousVote.getOptionId() == option.getOptionId()) {
        radioButton.setSelected(true);
      }


      buttonGroup.add(radioButton);
      optionsPanel.add(radioButton);
    }

    add(new JScrollPane(optionsPanel), BorderLayout.CENTER);

    JButton voteButton = new JButton("Submit Vote");

    if (poll.isClosed()) {
      voteButton.setEnabled(false);

      for (java.awt.Component component : optionsPanel.getComponents()) {
        component.setEnabled(false);
      }
    }
    add(voteButton, BorderLayout.SOUTH);

    voteButton.addActionListener(e -> submitVote());
  }

  /**
   * Submits the user's selected option as a vote.
   */
  private void submitVote() {
    ButtonModel selected = buttonGroup.getSelection();

    if (selected == null) {
      JOptionPane.showMessageDialog(this, "PLease select an option first.");
      return;
    }

    try {
      int optionId = Integer.parseInt(selected.getActionCommand());

      controller.vote(poll.getPollId(), optionId, user);

      refreshVoteCounts();

      JOptionPane.showMessageDialog(this, "Your vote has been updated successfully!");

    } catch (Exception e) {
      JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  /**
   * Refreshes the displayed poll information and vote counts.
   */
  private void refreshVoteCounts() {
    PollOption[] options = poll.getOptions().toArray(new PollOption[0]);

    for (int i = 0; i < options.length; i++) {
      JRadioButton radioButton = (JRadioButton) optionsPanel.getComponent(i);
      PollOption option = options[i];
      radioButton.setText(option.getDateTime().toString()
          + " - Votes: " + poll.getVoteCount(option));
    }

    optionsPanel.revalidate();
    optionsPanel.repaint();
  }
}