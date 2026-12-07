package view;

import interface_adapters.controllers.CreatePollController;
import entity.Task;
import entity.User;
import interface_adapters.memento.MementoHistory;
import interface_adapters.view_models.PollMemento;
import interface_adapters.view_models.PollViewModel;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 * Provides the interface for creating an availability poll.
 *
 * Allows users to enter a poll title, add date and time options,
 * remove options, create the poll, and undo previous changes.
 */
public class CreatePollView extends JPanel{
    private final CreatePollController controller;
    private final Task task;
    private final User creator;
    private final PollViewModel viewModel;

    private final JTextField dateTimeField;
    private final JTextField titleField;
    private final DefaultListModel<String> optionsModel;
    private final JList<String> optionsList;

    private final List<LocalDateTime> options = new ArrayList<>();

    private final Runnable onPollCreated;
    private final MementoHistory<PollMemento> history = new MementoHistory<>();

    public CreatePollView(CreatePollController controller, Task task, User creator, Runnable onPollCreated, PollViewModel viewModel){
        this.controller= controller;
        this.task= task;
        this.creator= creator;
        this.onPollCreated= onPollCreated;
        this.viewModel= viewModel;

        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));

        dateTimeField = new JTextField();
        titleField = new JTextField();
        optionsModel = new DefaultListModel<>();

        JButton undoButton = new JButton("Undo");

        form.add(undoButton);

        undoButton.addActionListener(e -> {
            if (history.canUndo()) {
                restoreMemento(history.undo());
            }
        });

        form.add(new JLabel("Poll Title"));
        form.add(titleField);

        form.add(new JLabel("Date and time (yyyy-MM-ddTHH:mm):"));
        form.add(dateTimeField);

        JButton addOptionButton = new JButton("Add Option");
        JButton createPollButton = new JButton("Create Poll");
        JButton removeOptionButton = new JButton("Remove Selected Option");

        form.add(addOptionButton);
        form.add(removeOptionButton);
        form.add(createPollButton);

        add(form, BorderLayout.NORTH);
        optionsList = new JList<>(optionsModel);
        add(new JScrollPane(optionsList), BorderLayout.CENTER);

        addOptionButton.addActionListener(e -> addOption());
        removeOptionButton.addActionListener(e -> removeOption());
        createPollButton.addActionListener(e -> createPoll());
    }
    /**
     * Adds a new date and time option to the poll creation form.
     */
    private void addOption() {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(dateTimeField.getText());

            history.save(createMemento());

            options.add(dateTime);
            optionsModel.addElement(dateTime.toString());

            dateTimeField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date and time.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void createPoll() {
        try {
            viewModel.setSuccess(false);
            viewModel.setMessage(null);

            controller.createPoll(titleField.getText(), task, creator, options);
            history.clear();
            onPollCreated.run();

            JOptionPane.showMessageDialog(this, "Poll successfully created!");


            if (viewModel.isSuccess()) {
                onPollCreated.run();
                JOptionPane.showMessageDialog(this, "Poll successfully created!");
            } else {
                JOptionPane.showMessageDialog(this, viewModel.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private PollMemento createMemento() {
        return new PollMemento(options);
    }

    private void restoreMemento(PollMemento memento) {
        options.clear();
        options.addAll(memento.getOptions());

        optionsModel.clear();

        for (LocalDateTime option : options) {
            optionsModel.addElement(option.toString());
        }
    }
    /**
     * Removes a selected date and time option from the form.
     */
    private void removeOption() {
        int selectedIndex = optionsList.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select an option to remove.");
            return;
        }

        options.remove(selectedIndex);
        optionsModel.remove(selectedIndex);
    }
}
