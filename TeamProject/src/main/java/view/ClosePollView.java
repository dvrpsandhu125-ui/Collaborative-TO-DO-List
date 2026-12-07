package view;

import interface_adapters.controllers.ClosePollController;
import entity.AvailabilityPoll;
import entity.PollOption;
import entity.User;
import interface_adapters.controllers.VoteOnPollController;

import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * Provides the interface for closing an availability poll.
 *
 * Allows the poll creator to select and confirm one of the
 * available options as the final scheduled date and time.
 */
public class ClosePollView extends JPanel {
    private final AvailabilityPoll poll;
    private final User user;
    private final ClosePollController controller;

    private final JComboBox<String> optionBox;
    private final List<PollOption> options;

    private final Runnable onPollClosed;

    public ClosePollView(AvailabilityPoll poll, User user, ClosePollController controller, Runnable onPollClosed) {
        this.poll = poll;
        this.user = user;
        this.controller = controller;
        this.onPollClosed= onPollClosed;

        setLayout(new BorderLayout());

        options = poll.getOptions();
        optionBox = new JComboBox<>();

        JLabel title = new JLabel("Close Availability Poll");

        for (PollOption option : options) {
            optionBox.addItem(option.getDateTime().toString());
        }

        JButton closeButton = new JButton("Confirm and Close Poll");

        add(title, BorderLayout.NORTH);
        add(optionBox, BorderLayout.CENTER);
        add(closeButton, BorderLayout.SOUTH);

        closeButton.addActionListener(e -> closePoll());
    }
    /**
     * Submits the selected option for confirmation and closes the poll.
     */
    private void closePoll() {
        int selectedIndex = optionBox.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an option.");
            return;
        }

        try {
            PollOption selectedOption = options.get(selectedIndex);

            controller.closePoll(poll.getPollId(), user, selectedOption);

            JOptionPane.showMessageDialog(this, "Poll closed successfully!");

            optionBox.setEnabled(false);
            onPollClosed.run();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
