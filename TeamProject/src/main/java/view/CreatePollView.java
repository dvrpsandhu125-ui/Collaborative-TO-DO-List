package view;

import entity.Task;
import entity.User;
import interface_adapters.memento.MementoHistory;
import interface_adapters.poll.presenters.CreatePollController;
import interface_adapters.poll.presenters.PollMemento;
import interface_adapters.poll.presenters.PollViewModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import org.jdatepicker.JDatePicker;
import org.jdatepicker.LocalDateModel;

/**
 * Provides the interface for creating an availability poll.
 *
 * <p>Allows users to enter a poll title, add date and time options,
 * remove options, create the poll, and undo previous changes.
 */
public class CreatePollView extends JPanel {
  private final CreatePollController controller;
  private final Task task;
  private final User creator;
  private final PollViewModel viewModel;
  private final LocalDateModel dateModel;

  private final JDatePicker datePicker;
  private final JSpinner timeSpinner;
  private final JTextField titleField;
  private final DefaultListModel<String> optionsModel;
  private final JList<String> optionsList;

  private final List<LocalDateTime> options = new ArrayList<>();

  private final Runnable onPollCreated;
  private final MementoHistory<PollMemento> history = new MementoHistory<>();
  private boolean updatingFields = false;
  private String currentTitle = "";
  private String currentDateTime = "";

  /**
   * Constructs the create poll view and initializes its components.
   *
   * @param controller the controller for the create poll use case
   * @param task the task associated with the poll
   * @param creator the user creating the poll
   * @param onPollCreated the callback executed after successful poll creation
   * @param viewModel the view model responsible for managing poll state
   */
  public CreatePollView(CreatePollController controller, Task task,
                        User creator, Runnable onPollCreated, PollViewModel viewModel) {
    this.controller = controller;
    this.task = task;
    this.creator = creator;
    this.onPollCreated = onPollCreated;
    this.viewModel = viewModel;

    setLayout(new BorderLayout());

    final JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));

    timeSpinner = new JSpinner(new SpinnerDateModel());
    timeSpinner.setEditor(new JSpinner.DateEditor(timeSpinner, "h:mm a"));

    titleField = new JTextField();
    optionsModel = new DefaultListModel<>();

    dateModel = new LocalDateModel();
    datePicker = new JDatePicker(dateModel);

    JButton undoButton = new JButton("Undo");


    undoButton.addActionListener(e -> {
      if (history.canUndo()) {
        this.restoreMemento(history.undo());
      }
    });

    form.add(new JLabel("Poll Title"));
    form.add(titleField);

    form.add(new JLabel("Select Date:"));
    form.add(datePicker);

    form.add(new JLabel("Select Time:"));
    form.add(timeSpinner);

    JButton addOptionButton = new JButton("Add Option");
    JButton createPollButton = new JButton("Create Poll");
    JButton removeOptionButton = new JButton("Remove Selected Option");

    form.add(addOptionButton);
    form.add(removeOptionButton);
    form.add(undoButton);
    form.add(createPollButton);

    add(form, BorderLayout.NORTH);
    optionsList = new JList<>(optionsModel);
    add(new JScrollPane(optionsList), BorderLayout.CENTER);

    addOptionButton.addActionListener(e -> addOption());
    removeOptionButton.addActionListener(e -> removeOption());
    createPollButton.addActionListener(e -> createPoll());

    titleField.getDocument().addDocumentListener(new DocumentListener() {

      private void updateTitle() {
        if (updatingFields) {
          return;
        }

        history.save(createMemento());
        currentTitle = titleField.getText();
      }

      @Override
      public void insertUpdate(DocumentEvent e) {
        updateTitle();
      }

      @Override
      public void removeUpdate(DocumentEvent e) {
        updateTitle();
      }

      @Override
      public void changedUpdate(DocumentEvent e) {
        updateTitle();
      }
    });
  }

  /**
   * Adds a new date and time option to the poll creation form.
   */
  private void addOption() {
    try {
      LocalDate date = dateModel.getValue();

      if (date == null) {
        JOptionPane.showMessageDialog(this, "Please select a date.");
        return;
      }

      Date selectedTime = (Date) timeSpinner.getValue();

      LocalTime time = selectedTime.toInstant()
          .atZone(java.time.ZoneId.systemDefault())
          .toLocalTime();

      time = time.withSecond(0).withNano(0);

      LocalDateTime dateTime = LocalDateTime.of(date, time);

      currentDateTime = dateTime.toString();

      history.save(createMemento());

      options.add(dateTime);
      optionsModel.addElement(dateTime.toString());

      dateModel.setValue(null);
      currentDateTime = "";

    } catch (Exception e) {
      JOptionPane.showMessageDialog(
          this,
          "Please select a valid date and time.",
          "Invalid Input",
          JOptionPane.ERROR_MESSAGE
      );
    }
  }

  private void createPoll() {
    try {
      viewModel.setSuccess(false);
      viewModel.setMessage(null);

      controller.createPoll(titleField.getText(), task, creator, options);

      if (viewModel.isSuccess()) {
        history.clear();
        onPollCreated.run();
        JOptionPane.showMessageDialog(this, "Poll successfully created!");
      } else {
        JOptionPane.showMessageDialog(this, viewModel.getMessage(), "Error",
            JOptionPane.ERROR_MESSAGE);
      }
    } catch (Exception e) {
      JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
  }

  private PollMemento createMemento() {
    return new PollMemento(currentTitle, currentDateTime, options);
  }

  private void restoreMemento(PollMemento memento) {
    updatingFields = true;

    try {
      currentTitle = memento.getTitle();
      titleField.setText(currentTitle);

      currentDateTime = memento.getDateTime();

      options.clear();
      options.addAll(memento.getOptions());

      optionsModel.clear();

      for (LocalDateTime option : options) {
        optionsModel.addElement(option.toString());
      }
    } finally {
      updatingFields = false;
    }
  }

  /**
   * Removes a selected date and time option from the form.
   */
  private void removeOption() {
    int selectedIndex = optionsList.getSelectedIndex();

    if (selectedIndex == -1) {
      JOptionPane.showMessageDialog(this, "Please select an option to remove.");
      return;
    }
    history.save(createMemento());
    options.remove(selectedIndex);
    optionsModel.remove(selectedIndex);
  }
}