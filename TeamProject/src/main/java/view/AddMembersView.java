package view;

import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupViewModelListener;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

/**
 * Displays the interface for adding members to a group.
 *
 * <p>Allows users to add members by username, view existing group members,
 * and receive feedback on membership operations.
 */
public class AddMembersView extends JPanel implements GroupViewModelListener {
  private final String viewName = "invite members";
  private final GroupViewModel viewModel;
  private GroupController controller;
  private Runnable onBack = () -> {
  };

  private final JTextField usernameField = new JTextField(15);
  private final DefaultListModel<String> membersModel = new DefaultListModel<>();
  private final JLabel errorLabel = new JLabel(" ");
  private final JButton backButton = new JButton("← Back");
  private final JButton addButton = new JButton("Add");

  /**
   * Constructs the add members view and initializes its components.
   *
   * @param viewModel the view model responsible for managing group state
   */
  public AddMembersView(GroupViewModel viewModel) {
    this.viewModel = viewModel;
    viewModel.addListener(this);

    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    errorLabel.setForeground(Color.RED);

    JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
    top.add(backButton);

    JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    searchRow.add(new JLabel("Search username:"));
    searchRow.add(usernameField);
    searchRow.add(addButton);

    add(top);
    add(searchRow);
    add(errorLabel);
    add(new JLabel("Members:"));
    add(new JScrollPane(new JList<>(membersModel)));

    addButton.addActionListener(e -> {
      GroupState s = viewModel.getState();
      controller.addMember(s.getUsername(), s.getGroupId(), usernameField.getText());
      usernameField.setText("");
    });
    backButton.addActionListener(e -> onBack.run());
  }

  @Override
  public void stateChanged() {
    GroupState s = viewModel.getState();
    membersModel.clear();
    for (String member : s.getMembers()) {
      membersModel.addElement(member);
    }
    errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
  }

  @Override
  public void undoStateChanged() {
    // No action needed if AddMembersView does not use undo functionality.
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
}