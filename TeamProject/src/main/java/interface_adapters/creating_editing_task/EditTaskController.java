package interface_adapters.creating_editing_task;

import entity.User;
import use_case.create_editing_task.creating_task.CreateTaskInputBoundary;
import use_case.create_editing_task.creating_task.CreateTaskInputData;
import use_case.create_editing_task.editing_task.EditTaskInputBoundary;
import use_case.create_editing_task.editing_task.EditTaskInputData;

import java.time.LocalDate;
import java.util.List;

public class EditTaskController {

    private final EditTaskInputBoundary editTaskUseCaseInteractor;

    public EditTaskController( EditTaskInputBoundary interactor){
        editTaskUseCaseInteractor = interactor;
    }

    public void execute( String groupId,
                         int taskId,
                         String name,
                         String description,
                         String status,
                         LocalDate deadline,
                         String location,
                         List<String> assignedMembers){

        final EditTaskInputData inputData = new EditTaskInputData(groupId, taskId, name, description, status, deadline, location,
                assignedMembers);
        editTaskUseCaseInteractor.execute( inputData );
    }
}
