package view;

import interface_adapters.controllers.CreatePollController;
import entity.Task;
import entity.User;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CreatePollView extends JPanel{
    private final CreatePollController controller;
    private final Task task;
    private final User creator;

    private final JTextField dateTimeField;
    private final JTextField titleField;
    private final DefaultListModel<String> optionsModel;

    private final List<LocalDateTime> options = new ArrayList<>();

    private final Runnable onPollCreated;

    public CreatePollView(CreatePollController controller, Task task, User creator, Runnable onPollCreated){
        this.controller= controller;
        this.task= task;
        this.creator= creator;
        this.onPollCreated= onPollCreated;

        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));

        dateTimeField = new JTextField();
        titleField = new JTextField();
        optionsModel = new DefaultListModel<>();

        form.add(new JLabel("Poll Title"));
        form.add(titleField);

        form.add(new JLabel("Date and time (yyyy-MM-ddTHH:mm):"));
        form.add(dateTimeField);

        JButton addOptionButton = new JButton("Add Option");
        JButton createPollButton = new JButton("Create Poll");

        form.add(addOptionButton);
        form.add(createPollButton);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(new JList<>(optionsModel)), BorderLayout.CENTER);

        addOptionButton.addActionListener(e -> addOption());
        createPollButton.addActionListener(e -> createPoll());
    }

    private void addOption() {
        try {
            LocalDateTime dateTime = LocalDateTime.parse(dateTimeField.getText());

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
            controller.createPoll(titleField.getText(), task, creator, options);
            onPollCreated.run();

            JOptionPane.showMessageDialog(this, "Poll successfully created!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
