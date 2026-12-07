package use_case.vote_on_poll;
/**
 * Defines how the vote use case communicates its result to the presentation layer.
 */
public interface VoteOnPollOutputBoundary {
    /**
     * Prepares the view after a vote has been submitted successfully.
     *
     * @param outputData the result of the vote operation
     */
    void prepareSuccessView(VoteOnPollOutputData outputData);
}
