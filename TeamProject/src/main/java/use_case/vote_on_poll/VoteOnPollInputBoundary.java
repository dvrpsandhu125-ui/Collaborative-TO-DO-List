package use_case.vote_on_poll;
/**
 * Defines the input operation for submitting a vote in an availability poll.
 */
public interface VoteOnPollInputBoundary {
    /**
     * Executes the vote on poll use case.
     *
     * @param InputData the information required to submit the vote
     */
    void vote(VoteOnPollInputData InputData);
}
