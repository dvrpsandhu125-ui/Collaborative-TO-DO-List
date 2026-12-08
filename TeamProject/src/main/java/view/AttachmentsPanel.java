package view;

import interface_adapters.manage_attachments.AttachmentController;
import interface_adapters.manage_attachments.AttachmentState;
import interface_adapters.manage_attachments.AttachmentViewModel;
import interface_adapters.manage_attachments.AttachmentViewModelListener;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/**
 * Displays and manages attachments associated with a task.
 *
 * <p>Allows users to upload attachments, open attached files, and download
 * group files as a ZIP archive.
 */
public class AttachmentsPanel extends JPanel implements AttachmentViewModelListener {
  private final AttachmentViewModel viewModel;
  private AttachmentController controller;

  private final DefaultListModel<AttachmentState.Row> listModel = new DefaultListModel<>();
  private final JList<AttachmentState.Row> list = new JList<>(listModel);
  private final JLabel messageLabel = new JLabel(" ");
  private final JButton attachButton = new JButton("Attach file");
  private final JButton openButton = new JButton("Open");
  private final JButton exportButton = new JButton("Download group files (ZIP)");

  /**
   * Constructs the attachments panel and initializes its components.
   *
   * @param viewModel the view model responsible for managing attachment state
   */
  public AttachmentsPanel(AttachmentViewModel viewModel) {
    this.viewModel = viewModel;
    viewModel.addListener(this);

    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    final JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttons.add(attachButton);
    buttons.add(openButton);

    final JPanel exportRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
    exportRow.add(exportButton);

    add(new JLabel("Attachments:"));
    add(new JScrollPane(list));
    add(buttons);
    add(messageLabel);
    add(exportRow);

    attachButton.addActionListener(e -> chooseAndAttach());
    openButton.addActionListener(e -> openSelected());
    exportButton.addActionListener(e -> chooseAndExport());
  }

  private void chooseAndAttach() {
    final JFileChooser chooser = new JFileChooser();
    if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
      return;                                   // cancelled: nothing changes
    }
    final File file = chooser.getSelectedFile();
    final AttachmentState state = viewModel.getState();
    runInBackground("Uploading " + file.getName() + "...",
        () -> controller.addAttachment(state.getUsername(), state.getTaskId(), file));
  }

  private void chooseAndExport() {
    final JFileChooser chooser = new JFileChooser();
    final AttachmentState state = viewModel.getState();
    chooser.setSelectedFile(new File("group-files.zip"));
    if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
      return;
    }
    File destination = chooser.getSelectedFile();
    if (!destination.getName().toLowerCase().endsWith(".zip")) {
      destination = new File(destination.getPath() + ".zip");
    }
    final File finalDestination = destination;
    runInBackground("Preparing ZIP...",
        () -> controller.exportGroupFiles(state.getUsername(),
            state.getGroupId(), finalDestination));
  }

  private void openSelected() {
    final AttachmentState.Row row = list.getSelectedValue();
    if (row == null) {
      return;
    }
    try {
      if (!Desktop.isDesktopSupported()
          || !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
        throw new UnsupportedOperationException();
      }

      Desktop.getDesktop().browse(URI.create(row.getUrl()));

    } catch (IOException | UnsupportedOperationException
             | IllegalArgumentException e) {

      messageLabel.setForeground(Color.RED);
      messageLabel.setText("Could not open the file.");
    }
  }

  /**
   * Executes a use case on a background thread to avoid blocking the Swing interface.
   *
   * @param busyText the message displayed while the operation is running
   * @param work the operation to execute in the background
   */
  private void runInBackground(String busyText, Runnable work) {
    messageLabel.setForeground(Color.DARK_GRAY);
    messageLabel.setText(busyText);
    setButtonsEnabled(false);
    new SwingWorker<Void, Void>() {
      @Override
      protected Void doInBackground() {
        work.run();
        return null;
      }

      @Override
      protected void done() {
        setButtonsEnabled(true);
      }
    }.execute();
  }

  private void setButtonsEnabled(boolean enabled) {
    attachButton.setEnabled(enabled);
    openButton.setEnabled(enabled);
    exportButton.setEnabled(enabled);
  }

  @Override
  public void stateChanged() {
    // Presenters run on the background thread, so hop back to the Swing thread.
    SwingUtilities.invokeLater(() -> {
      final AttachmentState state = viewModel.getState();
      listModel.clear();
      for (AttachmentState.Row row : state.getRows()) {
        listModel.addElement(row);
      }
      messageLabel.setForeground(state.isError() ? Color.RED : new Color(0, 110, 0));
      messageLabel.setText(state.getMessage().isEmpty() ? " " : state.getMessage());
    });
  }

  public void setController(AttachmentController controller) {
    this.controller = controller;
  }
}