package use_case.create_poll;
/**
 * Defines the input operation for creating an availability poll.
 */
public interface CreatePollInputBoundary {
    /**
     * Executes the create poll use case.
     *
     * @param inputData the information required to create the poll
     */
    void createPoll(CreatePollInputData inputData);
}
