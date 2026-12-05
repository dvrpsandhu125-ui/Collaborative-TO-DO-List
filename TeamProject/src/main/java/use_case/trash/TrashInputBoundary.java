package use_case.trash;

public interface TrashInputBoundary {
    void moveToTrash(TrashInputData inputData);

    void restore(TrashInputData inputData);

    void showTrash(String groupId);
}
