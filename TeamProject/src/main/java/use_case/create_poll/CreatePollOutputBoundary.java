package use_case.create_poll;

public interface CreatePollOutputBoundary {
    void prepareSuccessView(CreatePollOutputData outputData);

    void prepareFailView(String errorMessage);
}
