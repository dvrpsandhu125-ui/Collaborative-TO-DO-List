package view;
import interface_adapters.creating_editing_task.EditTaskViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModelListener;
import interface_adapters.creating_editing_task.CreateTaskViewModel;
import interface_adapters.creating_editing_task.EditTaskViewModel;
import interface_adapters.creating_editing_task.CreateTaskState;
import interface_adapters.creating_editing_task.EditTaskState;
import entity.Task;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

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

    public TaskTableView(TaskTableViewModel taskTableViewModel, CreateTaskViewModel createTaskViewModel,
                         EditTaskViewModel editTaskViewModel) {

        this.taskTableViewModel = taskTableViewModel;
        this.createTaskViewModel = createTaskViewModel;
        this.editTaskViewModel = editTaskViewModel;


        this.taskTableViewModel.addListener(this);

        JPanel header = new JPanel(new GridLayout(1, 6));

        header.setBackground(HEADER_COLOR);

        header.add(new JLabel("Task Name"));
        header.add(new JLabel("Description"));
        header.add(new JLabel("Status"));
        header.add(new JLabel("Deadline"));
        header.add(new JLabel("Location"));
        header.add(new JLabel("Edit"));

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
        this.add(createButton, BorderLayout.NORTH);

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

        refreshTable();
    }

    @Override
    public void stateChanged() {
        refreshTable();

    }

    private void refreshTable() {

        tasksPanel.removeAll();

        for (Task task : taskTableViewModel.getState().getTasks()) {
            tasksPanel.add(createTaskRow(task));
        }

        tasksPanel.revalidate();
        tasksPanel.repaint();
    }

    private JPanel createTaskRow(Task task) {

        JPanel row = new JPanel(new BorderLayout(1, 6));
        row.setPreferredSize(new Dimension(0, 40));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        row.add(new JLabel(task.getTask_name()));
        row.add(new JLabel(task.getTask_description()));
        row.add(new JLabel(task.getTask_status()));

        row.add(new JLabel(
                task.getDeadline() == null
                        ? ""
                        : task.getDeadline().toString()
        ));

        row.add(new JLabel(task.getLocation()));

        JButton editButton = new JButton("Edit");

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                openEditTask(task);
            }
        });

        row.add(row, BorderLayout.CENTER);
        row.add(editButton, BorderLayout.EAST);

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
    }

    private void openEditTask(Task task) {
        EditTaskState state = new EditTaskState();

        state.setTaskId(task.getTask_id());
        state.setGroupId(task.getGroupId());
        state.setTaskName(task.getTask_name());
        state.setDescription(task.getTask_description());
        state.setStatus(task.getTask_status());
        state.setDeadline(task.getDeadline());
        state.setLocation(task.getLocation());
        state.setAvailableMembers(
                new ArrayList<>(
                        taskTableViewModel.getState().getAvailableMembers()
                )
        );
        editTaskViewModel.clearHistory();
        editTaskViewModel.setState(state);
        editTaskViewModel.notifyStateChanged();}
}
