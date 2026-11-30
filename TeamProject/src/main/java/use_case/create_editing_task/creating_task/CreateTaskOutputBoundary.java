package use_case.create_editing_task.creating_task;

import use_case.create_editing_task.editing_task.EditTaskOutputData;

public interface CreateTaskOutputBoundary {

    void prepareSuccessView(CreateTaskOutputData response);

    void prepareFailView(String response);
}
