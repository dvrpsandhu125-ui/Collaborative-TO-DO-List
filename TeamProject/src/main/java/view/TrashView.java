package view;

import interface_adapters.trash.TrashController;
import interface_adapters.trash.TrashItem;
import interface_adapters.trash.TrashViewModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

/**
 * Provides the interface for managing active and trashed tasks.
 *
 * <p>Allows users to move tasks to the trash and restore previously deleted tasks.
 */
public class TrashView extends JPanel {
  private final TrashController controller;
  private final TrashViewModel viewModel;
  private final String groupId;

  private final DefaultListModel<TrashItem> activeModel = new DefaultListModel<>();
  private final DefaultListModel<TrashItem> trashedModel = new DefaultListModel<>();
  private final JList<TrashItem> activeList = new JList<>(activeModel);
  private final JList<TrashItem> trashedList = new JList<>(trashedModel);
  private final JLabel messageLabel = new JLabel(" ");

  /**
   * Constructs the trash view and initializes its components.
   *
   * @param controller the controller responsible for moving and restoring tasks
   * @param viewModel the view model responsible for the trash state
   * @param groupId the ID of the group whose tasks are displayed
   */
  public TrashView(TrashController controller, TrashViewModel viewModel, String groupId) {
    this.controller = controller;
    this.viewModel = viewModel;
    this.groupId = groupId;

    setLayout(new BorderLayout(10, 10));
    setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    activeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    trashedList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    JPanel lists = new JPanel(new GridLayout(1, 2, 10, 0));
    lists.add(buildColumn("Tasks", activeList, "Move to trash", this::onMoveToTrash));
    lists.add(buildColumn("Trash", trashedList, "Restore", this::onRestore));
    add(lists, BorderLayout.CENTER);

    messageLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
    add(messageLabel, BorderLayout.SOUTH);

    viewModel.addListener(this::refresh);
  }

  private JPanel buildColumn(String title, JList<TrashItem> list,
                             String buttonText, Runnable action) {
    JPanel column = new JPanel(new BorderLayout(5, 5));
    column.add(new JLabel(title), BorderLayout.NORTH);
    column.add(new JScrollPane(list), BorderLayout.CENTER);
    JButton button = new JButton(buttonText);
    button.addActionListener(e -> action.run());
    JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttonRow.add(button);
    column.add(buttonRow, BorderLayout.SOUTH);
    return column;
  }

  private void onMoveToTrash() {
    TrashItem selected = activeList.getSelectedValue();
    if (selected == null) {
      messageLabel.setText("Select a task first.");
      return;
    }
    controller.moveToTrash(selected.getId(), groupId);
  }

  private void onRestore() {
    TrashItem selected = trashedList.getSelectedValue();
    if (selected == null) {
      messageLabel.setText("Select a trashed task first.");
      return;
    }
    controller.restore(selected.getId(), groupId);
  }

  private void refresh() {
    activeModel.clear();
    for (TrashItem item : viewModel.getActiveItems()) {
      activeModel.addElement(item);
    }
    trashedModel.clear();
    for (TrashItem item : viewModel.getTrashedItems()) {
      trashedModel.addElement(item);
    }
    messageLabel.setText(viewModel.getMessage().isEmpty() ? " " : viewModel.getMessage());
    messageLabel.setForeground(viewModel.isError() ? Color.RED : Color.BLACK);
  }
}