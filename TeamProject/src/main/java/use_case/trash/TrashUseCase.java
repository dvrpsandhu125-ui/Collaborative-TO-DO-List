package use_case.trash;

import entity.Task;

public class TrashUseCase {
    private final TrashDataAccessInterface dataAccess;

    public TrashUseCase(TrashDataAccessInterface dataAccess) {
        this.dataAccess = dataAccess;
    }
}
