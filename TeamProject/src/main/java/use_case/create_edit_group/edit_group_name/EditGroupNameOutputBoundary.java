package use_case.create_edit_group.edit_group_name;

public interface EditGroupNameOutputBoundary {
    void prepareSuccessView(EditGroupNameOutputData outputData);

    void prepareFailView(String errorMessage);
}

