package interface_adapters.creating_editing_task;

import java.time.LocalDate;
import java.util.List;
import use_case.create_editing_task.editing_task.EditTaskInputBoundary;
import use_case.create_editing_task.editing_task.EditTaskInputData;

/**
 * Handles user requests to edit an existing task.
 *
 * <p>Converts user input into input data and passes it to the edit task
 * use case input boundary.
 */
public class EditTaskController {

  private final EditTaskInputBoundary editTaskUseCaseInteractor;

  /**
   * Constructs a controller for the edit task use case.
   *
   * @param interactor the input boundary for editing tasks
   */
  public EditTaskController(EditTaskInputBoundary interactor) {
    editTaskUseCaseInteractor = interactor;
  }

  /**
   * Executes the edit task use case with the updated task information.
   *
   * @param groupId the identifier of the associated group
   * @param taskId the identifier of the task to edit
   * @param name the updated name of the task
   * @param description the updated description of the task
   * @param status the updated status of the task
   * @param deadline the updated deadline of the task
   * @param location the updated location of the task
   * @param assignedMembers the updated list of assigned members
   */
  public void execute(String groupId,
                      int taskId,
                      String name,
                      String description,
                      String status,
                      LocalDate deadline,
                      String location,
                      List<String> assignedMembers) {

    final EditTaskInputData inputData = new EditTaskInputData(groupId, taskId, name,
        description, status, deadline, location, assignedMembers);
    editTaskUseCaseInteractor.execute(inputData);
  }
}