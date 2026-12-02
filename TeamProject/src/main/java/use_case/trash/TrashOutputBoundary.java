package use_case.trash;

public interface TrashOutputBoundary {
    void presentTrash(TrashOutputData outputData);

    void prepareFailView(String errorMessage);
}
