package view;

import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupViewModelListener;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class ManageGroupsView extends JPanel implements GroupViewModelListener {
    private final String viewName = "manage groups";
    private final GroupViewModel viewModel;
    private GroupController controller;
    private Runnable onBack = () -> { };
    private Runnable onCreateGroup = () -> { };
    private Consumer<String> onInvite = groupId -> { };// receives the group id
    private Consumer<String> onOpenTasks= groupId -> { };

    private final JPanel rowsPanel = new JPanel();
    private final Map<String, JTextField> nameFields = new LinkedHashMap<>();
    private final JLabel errorLabel = new JLabel(" ");

    public ManageGroupsView(GroupViewModel viewModel) {
        this.viewModel = viewModel;
        viewModel.addListener(this);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        errorLabel.setForeground(Color.RED);
        rowsPanel.setLayout(new BoxLayout(rowsPanel, BoxLayout.Y_AXIS));

        JButton backButton = new JButton("\u2190 Back");
        JButton createButton = new JButton("+ Create a group");
        JButton saveButton = new JButton("Save Changes");

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(backButton);
        JPanel createRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        createRow.add(createButton);

        add(top);
        add(createRow);
        add(new JLabel("Edit groups:"));
        add(new JScrollPane(rowsPanel));
        add(errorLabel);
        add(saveButton);

        backButton.addActionListener(e -> onBack.run());
        createButton.addActionListener(e -> onCreateGroup.run());
        saveButton.addActionListener(e -> {
            GroupState s = viewModel.getState();
            for (Map.Entry<String, JTextField> entry : nameFields.entrySet()) {
                String oldName = s.getGroups().get(entry.getKey());
                String newName = entry.getValue().getText();
                if (!newName.equals(oldName)) {
                    controller.editGroupName(s.getUsername(), entry.getKey(), newName);
                }
            }
        });
    }

    @Override
    public void stateChanged() {
        GroupState s = viewModel.getState();
        rowsPanel.removeAll();
        nameFields.clear();

        for (Map.Entry<String, String> group : s.getGroups().entrySet()) {
            JTextField nameField = new JTextField(group.getValue(), 15);
            JButton invite = new JButton("Invite");
            JButton leave = new JButton("Leave");
            JButton openTasks = new JButton("Open Tasks");
            openTasks.addActionListener(e -> onOpenTasks.accept(group.getKey()));
            leave.setEnabled(false);                       // no leave-group use case yet
            leave.setToolTipText("Not available yet");

            invite.addActionListener(e -> onInvite.accept(group.getKey()));

            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row.add(nameField);
            row.add(invite);
            row.add(leave);
            row.add(openTasks);
            rowsPanel.add(row);
            nameFields.put(group.getKey(), nameField);
        }
        errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
        rowsPanel.revalidate();
        rowsPanel.repaint();
    }

    public String getViewName() { return viewName; }
    public void setController(GroupController controller) { this.controller = controller; }
    public void setOnBack(Runnable onBack) { this.onBack = onBack; }
    public void setOnCreateGroup(Runnable r) { this.onCreateGroup = r; }
    public void setOnInvite(Consumer<String> onInvite) { this.onInvite = onInvite; }
    public void setOnOpenTasks(Consumer<String> onOpenTasks) {
        this.onOpenTasks = onOpenTasks;
    }
}