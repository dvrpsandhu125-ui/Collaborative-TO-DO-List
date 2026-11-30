package use_case.trash;

public class TrashUseCase {
    private final TrashDataAccessInterface dataAccess;

    public TrashUseCase(TrashDataAccessInterface dataAccess) {
        this.dataAccess = dataAccess;
    }
}
