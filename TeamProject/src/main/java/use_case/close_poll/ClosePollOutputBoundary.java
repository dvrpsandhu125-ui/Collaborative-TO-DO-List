package use_case.close_poll;
/**
 * Defines how the close poll use case communicates its result to the presentation layer.
 */
public interface ClosePollOutputBoundary {
    /**
     * Prepares the view after a poll has been closed successfully.
     *
     * @param outputData the result of the close poll operation
     */
    void prepareSuccessView(ClosePollOutputData outputData);
}
