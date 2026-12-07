package view;

import entity.User;
import interface_adapters.creating_editing_task.*;
import org.jdatepicker.JDatePicker;
import org.jdatepicker.LocalDateModel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Objects;


public class EditTaskView extends JPanel implements ActionListener, EditTaskViewModelListener {

    private static final Color FIELD_COLOR =
            new Color(213, 225, 237);

    private static final Color BUTTON_COLOR =
            new Color(169, 190, 211);

    private boolean updatingFields = false;

    private final String viewName = "edit task";
    private final EditTaskViewModel editTaskViewModel;
    private EditTaskController editTaskController;

    private final JTextField nameField = new JTextField(20);
    private final JTextArea descriptionField = new JTextArea(5, 20);
    private final JComboBox<String> statusBox =
            new JComboBox<>(new String[]{
                    "",
                    "Not Started",
                    "In Progress",
                    "Completed"
            });
    private final LocalDateModel deadlineModel = new LocalDateModel();
    private final JDatePicker deadlinePicker = new JDatePicker(deadlineModel);
    private final JTextField locationField = new JTextField(20);
    private final JList<String> assignedMembersList = new JList<>();
    private final JLabel errorLabel = new JLabel("");

    private final JButton saveChangesButton = new JButton("Save Changes");
    private final JButton cancelButton = new JButton("Cancel");
    private Runnable onCancel;
    private final JButton undoButton = new JButton("Undo");

    public EditTaskView(EditTaskViewModel editTaskViewModel) {

        this.editTaskViewModel = editTaskViewModel;
        this.editTaskViewModel.addListener(this);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        add(new JLabel("Edit Task"));

        add(new JLabel("Task Name"));
        add(nameField);

        add(new JLabel("Description"));
        add(new JScrollPane(descriptionField));

        this.add(new JLabel("Status"));
        this.add(statusBox);

        add(new JLabel("Deadline"));
        add(deadlinePicker);

        add(new JLabel("Location"));
        add(locationField);

        add(new JLabel("Assigned Members"));
        add(new JScrollPane(assignedMembersList));

        add(errorLabel);
        errorLabel.setPreferredSize(new Dimension(0, 25));
        errorLabel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 25));
        errorLabel.setForeground(Color.RED);

        nameField.setBackground(FIELD_COLOR);
        descriptionField.setBackground(FIELD_COLOR);
        deadlinePicker.setBackground(FIELD_COLOR);
        locationField.setBackground(FIELD_COLOR);
        statusBox.setBackground(FIELD_COLOR);
        assignedMembersList.setBackground(FIELD_COLOR);


        JPanel buttons = new JPanel();

        buttons.add(cancelButton);
        buttons.add(saveChangesButton);
        buttons.add(undoButton);
        saveChangesButton.setBackground(BUTTON_COLOR);
        saveChangesButton.setOpaque(true);
        saveChangesButton.setBorderPainted(false);
        saveChangesButton.setForeground(Color.BLACK);

        cancelButton.setBackground(FIELD_COLOR);
        cancelButton.setOpaque(true);
        cancelButton.setBorderPainted(false);
        cancelButton.setForeground(Color.BLACK);

        undoButton.setBackground(BUTTON_COLOR);
        undoButton.setOpaque(true);
        undoButton.setBorderPainted(false);
        undoButton.setForeground(Color.BLACK);


        saveChangesButton.addActionListener( new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (evt.getSource().equals(saveChangesButton)) {

                    final EditTaskState currentState =
                            editTaskViewModel.getState();

                    editTaskController.execute(
                            currentState.getGroupId(),
                            currentState.getTaskId(),
                            currentState.getTaskName(),
                            currentState.getDescription(),
                            currentState.getStatus(),
                            currentState.getDeadline(),
                            currentState.getLocation(),
                            currentState.getAssignedMembers()
                    );
                }
            }
        });
        cancelButton.addActionListener(evt -> {
            editTaskViewModel.clearHistory();
            if (onCancel != null) {
                onCancel.run();
            }
        });

        undoButton.addActionListener(evt -> {
            editTaskViewModel.undo();
        });

        nameField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                if (updatingFields) {
                    return;
                }

                editTaskViewModel.saveHistory();
                final EditTaskState currentState = editTaskViewModel.getState();
                currentState.setTaskName(nameField.getText());
                editTaskViewModel.setState(currentState);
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

        descriptionField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                if (updatingFields) {
                    return;
                }

                editTaskViewModel.saveHistory();
                final EditTaskState currentState = editTaskViewModel.getState();
                currentState.setDescription(descriptionField.getText());
                editTaskViewModel.setState(currentState);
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

        deadlineModel.addChangeListener(evt -> {
            if (updatingFields) {
                return;
            }

            final EditTaskState currentState =
                    editTaskViewModel.getState();

            LocalDate newDeadline = deadlineModel.getValue();

            if (!Objects.equals(currentState.getDeadline(), newDeadline)) {
                editTaskViewModel.saveHistory();

                currentState.setDeadline(newDeadline);

                editTaskViewModel.setState(currentState);
            }
        });

        statusBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                if (updatingFields) {
                    return;
                }

                editTaskViewModel.saveHistory();
                final EditTaskState state =
                        editTaskViewModel.getState();

                state.setStatus((String) statusBox.getSelectedItem());

                editTaskViewModel.setState(state);
            }
        });

        locationField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                if (updatingFields) {
                    return;
                }

                editTaskViewModel.saveHistory();
                final EditTaskState currentState = editTaskViewModel.getState();
                if(locationField.getText().isEmpty()) {
                    currentState.setLocation(null);
                }else{
                    currentState.setLocation(locationField.getText());}
                editTaskViewModel.setState(currentState);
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

        assignedMembersList.addListSelectionListener(
                new ListSelectionListener() {

                    private void updateState() {
                        if (updatingFields) {
                            return;
                        }

                        editTaskViewModel.saveHistory();
                        final EditTaskState state =
                                editTaskViewModel.getState();

                        if(assignedMembersList.isSelectionEmpty()){
                            state.setAssignedMembers(new ArrayList<>());
                        }else{
                            state.setAssignedMembers(
                                    assignedMembersList.getSelectedValuesList()
                            );}

                        editTaskViewModel.setState(state);
                    }

                    @Override
                    public void valueChanged(ListSelectionEvent evt) {

                        if (!evt.getValueIsAdjusting()){
                            updateState();}
                    }
                });

        add(buttons);
        nameField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        locationField.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        statusBox.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        deadlinePicker.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 35));

        for (Component component : getComponents()) {
            if (component instanceof JComponent) {
                ((JComponent) component).setAlignmentX(
                        Component.CENTER_ALIGNMENT
                );

            }
        }
    }

    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }


    @Override
    public void stateChanged() {
        updatingFields = true;
        setFields(editTaskViewModel.getState());
        errorLabel.setText(editTaskViewModel.getState().getError());
        updatingFields = false;

    }

    private void setFields(EditTaskState state){
        nameField.setText( state.getTaskName());
        descriptionField.setText( state.getDescription());
        statusBox.setSelectedItem(state.getStatus());
        deadlineModel.setValue(state.getDeadline());
        locationField.setText( state.getLocation());
        assignedMembersList.setListData(
                state.getAvailableMembers().toArray(new String[0])
        );

        for (int i = 0; i < state.getAvailableMembers().size(); i++) {

            String member = state.getAvailableMembers().get(i);

            if (state.getAssignedMembers().contains(member)) {
                assignedMembersList.addSelectionInterval(i, i);
            }
        }
    }

    public void setEditTaskController(EditTaskController editTaskController) {
        this.editTaskController = editTaskController; }

    public void setOnCancel(Runnable onCancel) {
        this.onCancel = onCancel;
    }
}