package interface_adapters.creating_editing_task;

import java.time.LocalDate;
import java.util.List;
import use_case.create_editing_task.creating_task.CreateTaskInputBoundary;
import use_case.create_editing_task.creating_task.CreateTaskInputData;

/**
 * Handles user requests to create a new task.
 *
 * <p>Converts user input into input data and passes it to the creating task
 * use case input boundary.
 */
public class CreateTaskController {

  private final CreateTaskInputBoundary createTaskUseCaseInteractor;

  /**
   * Constructs a controller for the creating task use case.
   *
   * @param interactor the input boundary for creating tasks
   */
  public CreateTaskController(CreateTaskInputBoundary interactor) {
    createTaskUseCaseInteractor = interactor;
  }

  /**
   * Executes the creating task use case with the specified task information.
   *
   * @param groupId the identifier of the associated group
   * @param name the name of the task
   * @param description the description of the task
   * @param status the current status of the task
   * @param deadline the deadline of the task
   * @param location the location associated with the task
   * @param assignedMembers the members assigned to the task
   */
  public void execute(String groupId,
                      String name,
                      String description,
                      String status,
                      LocalDate deadline,
                      String location,
                      List<String> assignedMembers) {

    final CreateTaskInputData inputData = new CreateTaskInputData(groupId, name, description,
        status, deadline, location, assignedMembers);
    createTaskUseCaseInteractor.execute(inputData);
  }

}