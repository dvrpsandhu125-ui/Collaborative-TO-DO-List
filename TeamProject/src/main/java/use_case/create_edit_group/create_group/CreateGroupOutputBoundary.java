package use_case.create_edit_group.create_group;

public interface CreateGroupOutputBoundary {
    void prepareSuccessView(CreateGroupOutputData outputData);

    void prepareFailView(String errorMessage);
}
