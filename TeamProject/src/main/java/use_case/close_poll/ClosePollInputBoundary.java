package use_case.close_poll;
/**
 * Defines the input operation for closing an availability poll.
 */
public interface ClosePollInputBoundary {
    /**
     * Executes the close poll use case.
     *
     * @param inputData the information required to close the poll
     */
    void closePoll(ClosePollInputData inputData);
}
