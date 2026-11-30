package view;
import interface_adapters.creating_editing_task.EditTaskViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModel;
import interface_adapters.creating_editing_task.TaskTableViewModelListener;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TaskTableView extends JPanel implements TaskTableViewModelListener {

    private final String viewName = "task table";
    private final TaskTableViewModel taskTableViewModel;
    private final JTable taskTable;
    private final DefaultTableModel tableModel;

    @Override
    public void stateChanged() {

    }
}
