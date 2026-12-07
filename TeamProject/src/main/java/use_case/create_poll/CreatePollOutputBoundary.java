package use_case.create_poll;
/**
 * Defines how the create poll use case communicates its result to the presentation layer.
 */
public interface CreatePollOutputBoundary {
    /**
     * Prepares the view after a poll has been created successfully.
     *
     * @param outputData the information about the created poll
     */
    void prepareSuccessView(CreatePollOutputData outputData);
    /**
     * Prepares the view when poll creation fails.
     *
     * @param errorMessage the error message describing the failure
     */
    void prepareFailView(String errorMessage);
}
