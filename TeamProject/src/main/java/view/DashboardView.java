package view;

import interface_adapters.switch_groups.SwitchGroupsController;

import interface_adapters.manage_dashboard.DashboardState;
import interface_adapters.manage_dashboard.DashboardViewModel;

import interface_adapters.manage_dashboard.DashboardViewModelListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

/**
 * The View for the Switch Groups Use Case.
 * Note: The dashboard itself is where you can switch groups!
 */

public class DashboardView extends JPanel implements ActionListener, DashboardViewModelListener {

  private static final String ADD_GROUP_COMMAND = "add group";
  private static final String MANAGE_GROUPS_COMMAND = "manage groups";
  private static final String EDIT_PROFILE_COMMAND = "edit profile";

  private final DashboardViewModel dashboardViewModel;
  private SwitchGroupsController switchGroupsController;
  private EditProfileView editProfileView;
  private Runnable onAddGroup = () -> {
  };
  private Runnable onManageGroups = () -> {
  };
  private Runnable onLogout = () -> {
  };

  private final JLabel welcomeLabel = new JLabel();
  private final JButton editProfileLink = new JButton("<html><u>Edit profile</u></html>");
  private final JPanel groupListPanel = new JPanel();
  private final JButton addGroupButton = new JButton("Add group");
  private final JButton manageGroupsButton = new JButton("Manage groups");
  private final JButton logoutButton = new JButton("Logout");

  public DashboardView(DashboardViewModel dashboardViewModel) {
    this.dashboardViewModel = dashboardViewModel;
    dashboardViewModel.addListener(this);

    // "Welcome, name!"
    welcomeLabel.setFont(welcomeLabel.getFont().deriveFont(Font.BOLD, 22f));
    welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);


    // "Edit profile" styled as an underlined link under the greeting
    editProfileLink.setBorderPainted(false);
    editProfileLink.setContentAreaFilled(false);
    editProfileLink.setFocusPainted(false);
    editProfileLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    editProfileLink.setAlignmentX(Component.CENTER_ALIGNMENT);
    editProfileLink.setActionCommand(EDIT_PROFILE_COMMAND);
    editProfileLink.addActionListener(this);

    // Scrollable list of groups: one clickable row per group
    groupListPanel.setLayout(new BoxLayout(groupListPanel, BoxLayout.Y_AXIS));
    final JScrollPane groupScrollPane = new JScrollPane(groupListPanel);
    groupScrollPane.setPreferredSize(new Dimension(350, 220));
    groupScrollPane.setMaximumSize(new Dimension(350, 220));
    groupScrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

    // Add group / Manage groups (teammates' use cases)
    addGroupButton.setActionCommand(ADD_GROUP_COMMAND);
    manageGroupsButton.setActionCommand(MANAGE_GROUPS_COMMAND);
    addGroupButton.addActionListener(this);
    manageGroupsButton.addActionListener(this);
    logoutButton.setActionCommand("logout");
    logoutButton.addActionListener(this);

    final JPanel bottomButtons = new JPanel();
    bottomButtons.add(addGroupButton);
    bottomButtons.add(manageGroupsButton);
    bottomButtons.setAlignmentX(Component.CENTER_ALIGNMENT);
    bottomButtons.add(logoutButton);

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    this.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
    this.add(welcomeLabel);
    this.add(Box.createVerticalStrut(5));
    this.add(editProfileLink);
    this.add(Box.createVerticalStrut(20));
    this.add(groupScrollPane);
    this.add(Box.createVerticalStrut(20));
    this.add(bottomButtons);

    refresh();
  }

  /**
   * Redraws the greeting and the group rows from the current state.
   */
  private void refresh() {
    final DashboardState state = dashboardViewModel.getState();
    final String rawName = state.getUsername() == null ? "" : state.getUsername();
    final String color = state.getColor();
    if (color != null && !color.isEmpty()) {
      // Escape < > & so a username can't break the HTML
      final String safeName = rawName.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
      welcomeLabel.setText("<html>Welcome, <font color='" + color + "'>" + safeName + "</font>!</html>");
    } else {
      welcomeLabel.setText("Welcome, " + rawName + "!");
    }
    groupListPanel.removeAll();
    final Map<String, String> groups = state.getGroups();

    if (groups.isEmpty()) {
      final JLabel emptyLabel = new JLabel("You're not in any groups yet.");
      emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
      groupListPanel.add(emptyLabel);
    } else {
      for (Map.Entry<String, String> group : groups.entrySet()) {
        final JButton groupRow = new JButton(group.getValue());
        // The row remembers its group's ID, so clicking it knows which group to enter.
        groupRow.setActionCommand(group.getKey());
        groupRow.addActionListener(this);
        groupRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        groupRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        groupListPanel.add(groupRow);
      }
    }

    groupListPanel.revalidate();
    groupListPanel.repaint();
  }

  @Override
  public void actionPerformed(ActionEvent evt) {
    final String command = evt.getActionCommand();

    if (EDIT_PROFILE_COMMAND.equals(command)) {
      openEditProfile();
    } else if (ADD_GROUP_COMMAND.equals(command)) {
      onAddGroup.run();
    } else if (MANAGE_GROUPS_COMMAND.equals(command)) {
      onManageGroups.run();
    } else if ("logout".equals(command)) {
      onLogout.run();
    } else {
      // Any other button is a group row; its action command is the group ID.
      switchGroupsController.execute(command);
    }
  }

  /**
   * Opens EditProfileView in a popup window on top of the dashboard.
   */
  private void openEditProfile() {
    final Window owner = SwingUtilities.getWindowAncestor(this);
    final JDialog dialog = new JDialog(owner, "Edit profile", Dialog.ModalityType.APPLICATION_MODAL);
    editProfileView.loadCurrentProfile();
    dialog.setContentPane(editProfileView);
    dialog.pack();
    dialog.setLocationRelativeTo(this);
    // Modal: waits here until Save succeeds or Back/Cancel is clicked.
    dialog.setVisible(true);
    // Redraw in case the username changed.
    refresh();
  }

  @Override
  public void stateChanged() {
    refresh();
  }

<<<<<<< HEAD
    /** Opens EditProfileView in a popup window on top of the dashboard. */
    private void openEditProfile() {
        final Window owner = SwingUtilities.getWindowAncestor(this);
        final JDialog dialog = new JDialog(owner, "Edit profile", Dialog.ModalityType.APPLICATION_MODAL);
        editProfileView.loadCurrentProfile();
        dialog.setContentPane(new Gradient(new java.awt.BorderLayout()));
        UIStyle.applyTo(editProfileView);
        dialog.add(editProfileView);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        // Modal: waits here until Save succeeds or Back/Cancel is clicked.
        dialog.setVisible(true);
        // Redraw in case the username changed.
        refresh();
    }
=======
  public void setSwitchGroupsController(SwitchGroupsController controller) {
    this.switchGroupsController = controller;
  }
>>>>>>> origin/main

  public void setEditProfileView(EditProfileView editProfileView) {
    this.editProfileView = editProfileView;
  }

  public void setOnAddGroup(Runnable onAddGroup) {
    this.onAddGroup = onAddGroup;
  }

  public void setOnManageGroups(Runnable onManageGroups) {
    this.onManageGroups = onManageGroups;
  }

  public void setOnLogout(Runnable onLogout) {
    this.onLogout = onLogout;
  }
}
