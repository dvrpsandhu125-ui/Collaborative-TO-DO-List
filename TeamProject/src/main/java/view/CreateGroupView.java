package view;

import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupViewModelListener;

import javax.swing.*;
import java.awt.*;

public class CreateGroupView extends JPanel implements GroupViewModelListener {
    private final String viewName = "create group";
    private final GroupViewModel viewModel;
    private GroupController controller;
    private Runnable onBack = () -> { };

    private final JTextField nameField = new JTextField(20);
    private final JLabel errorLabel = new JLabel(" ");
    private final JButton backButton = new JButton("\u2190 Back");
    private final JButton createButton = new JButton("Create");

    public CreateGroupView(GroupViewModel viewModel) {
        this.viewModel = viewModel;
        viewModel.addListener(this);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        errorLabel.setForeground(Color.RED);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(backButton);

        JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nameRow.add(new JLabel("Group name:"));
        nameRow.add(nameField);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.add(createButton);

        add(top);
        add(nameRow);
        add(errorLabel);
        add(bottom);

        nameField.getDocument().addDocumentListener((SimpleDocumentListener) () -> {
            viewModel.getState().setGroupName(nameField.getText());
        });

        createButton.addActionListener(e -> {
            GroupState s = viewModel.getState();
            controller.createGroup(s.getUsername(), s.getGroupName());
        });
        backButton.addActionListener(e -> onBack.run());
    }

    @Override
    public void stateChanged() {
        GroupState s = viewModel.getState();
        if (!nameField.getText().equals(s.getGroupName())) {
            nameField.setText(s.getGroupName());
        }
        errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
    }

    public String getViewName() { return viewName; }
    public void setController(GroupController controller) { this.controller = controller; }
    public void setOnBack(Runnable onBack) { this.onBack = onBack; }

    @Override
    public void undoStateChanged() {
        GroupState s = viewModel.getState();

        nameField.setText(s.getGroupName());
        errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
    }
}