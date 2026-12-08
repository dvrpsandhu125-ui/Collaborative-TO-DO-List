package view;

import interface_adapters.create_edit_group.GroupController;
import interface_adapters.create_edit_group.GroupState;
import interface_adapters.create_edit_group.GroupViewModel;
import interface_adapters.create_edit_group.GroupViewModelListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Provides the interface for creating a new group.
 *
 * <p>Allows users to enter a group name, submit a group creation request,
 * and receive validation feedback.
 */
public class CreateGroupView extends JPanel implements GroupViewModelListener {
  private final String viewName = "create group";
  private final GroupViewModel viewModel;
  private GroupController controller;
  private Runnable onBack = () -> {
  };

  private final JTextField nameField = new JTextField(20);
  private final JLabel errorLabel = new JLabel(" ");
  private final JButton backButton = new JButton("← Back");
  private final JButton createButton = new JButton("Create");

  /**
   * Constructs the create group view and initializes its components.
   *
   * @param viewModel the view model responsible for managing group state
   */
  public CreateGroupView(GroupViewModel viewModel) {
    this.viewModel = viewModel;
    viewModel.addListener(this);

    setLayout(new BorderLayout());
    setBorder(BorderFactory.createEmptyBorder(16, 24, 24, 24));
    errorLabel.setForeground(Color.RED);
    errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    final JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 5));
    top.add(backButton);

    final JLabel title = new JLabel("Create a Group");
    title.setFont(title.getFont().deriveFont(Font.BOLD, 26f));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    final JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
    nameRow.add(new JLabel("Group Name"));
    nameRow.add(nameField);
    nameRow.setAlignmentX(Component.CENTER_ALIGNMENT);

    final JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
    createButton.setPreferredSize(new Dimension(
            createButton.getPreferredSize().width + 40, createButton.getPreferredSize().height));
    bottom.add(createButton);
    bottom.setAlignmentX(Component.CENTER_ALIGNMENT);

    final JPanel center = new JPanel();
    center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
    center.add(Box.createVerticalGlue());
    center.add(title);
    center.add(Box.createVerticalStrut(50));
    center.add(nameRow);
    center.add(Box.createVerticalStrut(8));
    center.add(errorLabel);
    center.add(Box.createVerticalStrut(16));
    center.add(bottom);
    center.add(Box.createVerticalGlue());
    center.add(Box.createVerticalStrut(top.getPreferredSize().height));

    add(top, BorderLayout.NORTH);
    add(center, BorderLayout.CENTER);

    nameField.getDocument().addDocumentListener((SimpleDocumentListener) () -> {
      viewModel.getState().setGroupName(nameField.getText());
    });

    createButton.addActionListener(e -> {
      GroupState s = viewModel.getState();
      controller.createGroup(s.getUsername(), s.getGroupName());
    });
    backButton.addActionListener(e -> onBack.run());

    UIStyle.applyTo(this);
    nameRow.setMaximumSize(nameRow.getPreferredSize());
    bottom.setMaximumSize(bottom.getPreferredSize());
  }

  @Override
  public void stateChanged() {
    GroupState s = viewModel.getState();
    if (!nameField.getText().equals(s.getGroupName())) {
      nameField.setText(s.getGroupName());
    }
    errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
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

  @Override
  public void undoStateChanged() {
    GroupState s = viewModel.getState();

    nameField.setText(s.getGroupName());
    errorLabel.setText(s.getError().isEmpty() ? " " : s.getError());
  }
}