package view;

import entity.Task;
import interface_adapters.creating_editing_task.CreateTaskState;
import interface_adapters.creating_editing_task.CreateTaskViewModel;
import interface_adapters.creating_editing_task.EditTaskState;
import interface_adapters.creating_editing_task.EditTaskViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModelListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicScrollBarUI;

/**
 * Displays the tasks associated with the currently selected group.
 *
 * <p>Allows users to create and edit tasks, access availability polls
 * and attachments, and navigate to the trash view.
 */
public class TaskTableView extends JPanel implements TaskTableViewModelListener {

  private static final Color HEADER_COLOR =
      new Color(213, 225, 237);

  private static final Color SCROLL_THUMB_COLOR =
      new Color(169, 190, 211);

  private static final Color SCROLL_TRACK_COLOR =
      new Color(237, 242, 247);

  private final String viewName = "task table";
  private final TaskTableViewModel taskTableViewModel;
  private final CreateTaskViewModel createTaskViewModel;
  private final EditTaskViewModel editTaskViewModel;

  private final JPanel tasksPanel = new JPanel();
  private final JButton createButton =
      new JButton("Create Task");
  private final JButton backButton = new JButton("Back");
  private final JButton trashButton = new JButton("Trash");
  private Runnable onBack = () -> {
  };
  private Runnable onCreateTask = () -> {
  };
  private Runnable onEditTask = () -> {
  };
  private java.util.function.Consumer<Task> onOpenPolls = task -> {
  };
  private java.util.function.Consumer<String> onOpenTrash = groupId -> {
  };
  private java.util.function.Consumer<Task> onOpenAttachments =
      task -> {
      };

  /**
   * Constructs the task table view and initializes its components.
   *
   * @param taskTableViewModel the view model responsible for the task table state
   * @param createTaskViewModel the view model for creating tasks
   * @param editTaskViewModel the view model for editing tasks
   */
  public TaskTableView(TaskTableViewModel taskTableViewModel,
                       CreateTaskViewModel createTaskViewModel,
                       EditTaskViewModel editTaskViewModel) {

    this.taskTableViewModel = taskTableViewModel;
    this.createTaskViewModel = createTaskViewModel;
    this.editTaskViewModel = editTaskViewModel;


    this.taskTableViewModel.addListener(this);

    JPanel header = new JPanel(new GridLayout(1, 9, 6, 0));

    header.setBackground(HEADER_COLOR);

    header.add(new JLabel("Task Name"));
    header.add(new JLabel("Description"));
    header.add(new JLabel("Status"));
    header.add(new JLabel("Deadline"));
    header.add(new JLabel("Location"));
    header.add(new JLabel("Members"));
    header.add(new JLabel("Edit"));
    header.add(new JLabel("Polls"));
    header.add(new JLabel("Attachments"));

    header.setPreferredSize(new Dimension(0, 35));

    this.setLayout(new BorderLayout());
    tasksPanel.setLayout(
        new BoxLayout(tasksPanel, BoxLayout.Y_AXIS)
    );
    JScrollPane scrollPane = new JScrollPane(tasksPanel);
    scrollPane.setColumnHeaderView(header);

    scrollPane.getVerticalScrollBar().setUI(
        new BasicScrollBarUI() {
          @Override
          protected void configureScrollBarColors() {
            this.thumbColor = SCROLL_THUMB_COLOR;
            this.trackColor = SCROLL_TRACK_COLOR;
          }
        }
    );

    scrollPane.getHorizontalScrollBar().setUI(
        new BasicScrollBarUI() {
          @Override
          protected void configureScrollBarColors() {
            this.thumbColor = SCROLL_THUMB_COLOR;
            this.trackColor = SCROLL_TRACK_COLOR;
          }
        }
    );


    this.add(scrollPane, BorderLayout.CENTER);
    JPanel topPanel = new JPanel(new BorderLayout());

    JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    createButton.setPreferredSize(new Dimension(150, 30));
    centerPanel.add(createButton);

    topPanel.add(backButton, BorderLayout.WEST);
    topPanel.add(createButton, BorderLayout.CENTER);
    topPanel.add(trashButton, BorderLayout.EAST);

    this.add(topPanel, BorderLayout.NORTH);

    createButton.setBackground(HEADER_COLOR);
    createButton.setOpaque(true);
    createButton.setBorderPainted(false);
    createButton.setForeground(Color.BLACK);

    this.setBackground(Color.WHITE);
    tasksPanel.setBackground(Color.WHITE);

    scrollPane.getViewport().setBackground(Color.WHITE);

    createButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent evt) {
        openCreateTask();
      }
    });
    backButton.addActionListener(evt -> onBack.run());
    trashButton.addActionListener(evt ->
        onOpenTrash.accept(taskTableViewModel.getState().getGroupId()));

    refreshTable();
  }

  @Override
  public void stateChanged() {
    refreshTable();

  }

  private void refreshTable() {

    tasksPanel.removeAll();

    String selectedGroupId = taskTableViewModel.getState().getGroupId();


    for (Task task : taskTableViewModel.getState().getTasks()) {
      if (selectedGroupId
          != null && selectedGroupId.equals(task.getGroupId()) && !task.isDeleted()) {
        tasksPanel.add(createTaskRow(task));
      }
    }
    tasksPanel.revalidate();
    tasksPanel.repaint();
  }

  private JPanel createTaskRow(Task task) {

    JPanel row = new JPanel(new GridLayout(1, 9, 6, 0));
    row.setPreferredSize(new Dimension(0, 40));
    row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

    row.add(new JLabel(task.getTaskName()));
    row.add(new JLabel(task.getTaskDescription()));
    row.add(new JLabel(task.getTaskStatus()));

    row.add(new JLabel(
        task.getDeadline() == null
            ? ""
            : task.getDeadline().toString()
    ));

    row.add(new JLabel(task.getLocation()));
    row.add(new JLabel(
        String.join(", ", task.getAssignedMembers())
    ));

    JButton editButton = new JButton("Edit");

    editButton.addActionListener(evt -> openEditTask(task));

    row.add(editButton);

    JButton pollButton = new JButton("Polls");
    pollButton.addActionListener(evt -> onOpenPolls.accept(task));
    row.add(pollButton);

    JButton attachmentButton = new JButton("Attachments");

    attachmentButton.addActionListener(
        evt -> onOpenAttachments.accept(task)
    );

    row.add(attachmentButton);


    return row;
  }

  private void openCreateTask() {
    CreateTaskState state = new CreateTaskState();

    state.setGroupId(
        taskTableViewModel.getState().getGroupId());


    state.setAvailableMembers(
        new ArrayList<>(
            taskTableViewModel.getState().getAvailableMembers()
        )
    );

    createTaskViewModel.setState(state);
    createTaskViewModel.notifyStateChanged();
    onCreateTask.run();
  }

  private void openEditTask(Task task) {
    EditTaskState state = new EditTaskState();

    state.setTaskId(task.getTaskId());
    state.setGroupId(task.getGroupId());
    state.setTaskName(task.getTaskName());
    state.setDescription(task.getTaskDescription());
    state.setStatus(task.getTaskStatus());
    state.setDeadline(task.getDeadline());
    state.setLocation(task.getLocation());
    state.setAvailableMembers(
        new ArrayList<>(
            taskTableViewModel.getState().getAvailableMembers()
        )
    );

    state.setAssignedMembers(
        new ArrayList<>(task.getAssignedMembers())
    );
    editTaskViewModel.clearHistory();
    editTaskViewModel.setState(state);
    editTaskViewModel.notifyStateChanged();
    onEditTask.run();
  }

  public void setOnCreateTask(Runnable callback) {
    this.onCreateTask = callback;
  }

  public void setOnEditTask(Runnable callback) {
    this.onEditTask = callback;
  }

  public void setOnBack(Runnable callback) {
    this.onBack = callback;
  }

  public void setOnOpenPolls(java.util.function.Consumer<Task> callback) {
    this.onOpenPolls = callback;
  }

  public void setOnOpenTrash(java.util.function.Consumer<String> callback) {
    this.onOpenTrash = callback;
  }

  public void setOnOpenAttachments(java.util.function.Consumer<Task> callback) {
    this.onOpenAttachments = callback;
  }
}