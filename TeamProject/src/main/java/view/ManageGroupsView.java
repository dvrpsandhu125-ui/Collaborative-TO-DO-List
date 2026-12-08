package view;

import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupViewModelListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Provides the interface for managing a user's groups.
 *
 * <p>Allows users to create groups, edit group names, manage membership,
 * access group tasks, and undo unsaved changes.
 */
public class ManageGroupsView extends JPanel implements GroupViewModelListener {
  private final String viewName = "manage groups";
  private boolean updatingFields = false;
  private final GroupViewModel viewModel;
  private GroupController controller;
  private Runnable onBack = () -> {
  };
  private Runnable onCreateGroup = () -> {
  };
  private Consumer<String> onInvite = groupId -> {
  }; // receives the group id
  private Consumer<String> onOpenTasks = groupId -> {
  };
  private Consumer<String> onSeeMembers = groupId -> {
  };

  private final JPanel rowsPanel = new JPanel();
  private final Map<String, JTextField> nameFields = new LinkedHashMap<>();
  private final JLabel errorLabel = new JLabel(" ");

  /**
   * Constructs the group management view and initializes its components.
   *
   * @param viewModel the view model responsible for group management state
   */
  public ManageGroupsView(GroupViewModel viewModel) {
    this.viewModel = viewModel;
    viewModel.addListener(this);

    setLayout(new BorderLayout(10, 10));
    setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    errorLabel.setForeground(Color.RED);
    rowsPanel.setLayout(new BoxLayout(rowsPanel, BoxLayout.Y_AXIS));

    final JButton backButton = new JButton("← Back");
    final JButton createButton = new JButton("+ Create a group");
    final JButton saveButton = new JButton("Save Changes");
    final JButton undoButton = new JButton("Undo");


    JPanel top = new JPanel(new BorderLayout());

    JPanel createRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
    createRow.add(createButton);

    JPanel rightSpacer = new JPanel();
    rightSpacer.setPreferredSize(backButton.getPreferredSize());

    top.add(backButton, BorderLayout.WEST);
    top.add(createRow, BorderLayout.CENTER);
    top.add(rightSpacer, BorderLayout.EAST);

    final JScrollPane scrollPane = new JScrollPane(rowsPanel);

    final JPanel bottom = new JPanel(new BorderLayout());

    JPanel buttonsPanel = new JPanel(
        new FlowLayout(FlowLayout.CENTER, 15, 10));

    buttonsPanel.add(saveButton);
    buttonsPanel.add(undoButton);

    errorLabel.setHorizontalAlignment(SwingConstants.CENTER);

    bottom.add(errorLabel, BorderLayout.NORTH);
    bottom.add(buttonsPanel, BorderLayout.CENTER);


    add(top, BorderLayout.NORTH);
    add(scrollPane, BorderLayout.CENTER);
    add(bottom, BorderLayout.SOUTH);

    backButton.addActionListener(e -> {
      viewModel.clearHistory();
      onBack.run();
    });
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
    undoButton.addActionListener(evt -> {
      viewModel.undo();
    });
  }

  @Override
  public void stateChanged() {
    GroupState s = viewModel.getState();
    rowsPanel.removeAll();
    nameFields.clear();

    for (Map.Entry<String, String> group : s.getGroups().entrySet()) {
      JTextField nameField = new JTextField(s.getDraftGroupNames().getOrDefault(
          group.getKey(), group.getValue()), 15);
      nameField.getDocument().addDocumentListener(
          new DocumentListener() {

            private void documentListenerHelper() {
              if (updatingFields) {
                return;
              }

              viewModel.saveState();

              GroupState state = viewModel.getState();

              state.getDraftGroupNames().put(
                  group.getKey(),
                  nameField.getText()
              );

              viewModel.setState(state);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
              documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
              documentListenerHelper();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
              documentListenerHelper();
            }
          });
      final JButton invite = new JButton("Add");
      final JButton leave = new JButton("Leave");
      final JButton seeMembers = new JButton("See Members");
      final JButton openTasks = new JButton("Open Tasks");
      openTasks.addActionListener(e -> onOpenTasks.accept(group.getKey()));
      leave.setEnabled(true);                       // no leave-group use case yet
      leave.addActionListener(e -> {
        controller.leaveGroup(
            viewModel.getState().getUsername(),
            group.getKey()
        );
      });
      seeMembers.addActionListener(e -> onSeeMembers.accept(group.getKey()));

      invite.addActionListener(e -> onInvite.accept(group.getKey()));

      JPanel row = new JPanel(
          new FlowLayout(FlowLayout.LEFT, 10, 10));

      row.setPreferredSize(new Dimension(0, 65));
      row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 65));
      row.add(nameField);
      row.add(invite);
      row.add(leave);
      row.add(seeMembers);
      row.add(openTasks);
      rowsPanel.add(row);
      nameFields.put(group.getKey(), nameField);
    }
    errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
    UIStyle.applyTo(this);
    rowsPanel.revalidate();
    rowsPanel.repaint();
  }

  @Override
  public void undoStateChanged() {
    updatingFields = true;

    try {
      GroupState state = viewModel.getState();

      for (Map.Entry<String, JTextField> entry : nameFields.entrySet()) {
        entry.getValue().setText(
            state.getDraftGroupNames().getOrDefault(
                entry.getKey(),
                state.getGroups().get(entry.getKey())
            )
        );
      }
    } finally {
      updatingFields = false;
    }
  }

  public String getViewName() {
    return viewName;
  }

  public void setController(GroupController controller) {
    this.controller = controller;
  }

  public void setOnBack(Runnable onBack) {
    this.onBack = onBack;
  }

  public void setOnCreateGroup(Runnable r) {
    this.onCreateGroup = r;
  }

  public void setOnInvite(Consumer<String> onInvite) {
    this.onInvite = onInvite;
  }

  public void setOnOpenTasks(Consumer<String> onOpenTasks) {
    this.onOpenTasks = onOpenTasks;
  }

  public void setOnSeeMembers(Consumer<String> onSeeMembers) {
    this.onSeeMembers = onSeeMembers;
  }
}