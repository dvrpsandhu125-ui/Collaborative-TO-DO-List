package use_case.vote_on_poll;
/**
 * Stores the output information produced after a user votes in a poll.
 */
public class VoteOnPollOutputData {
    private final int pollId;
    private final String message;
    /**
     * Creates the output data for the vote operation.
     *
     * @param pollId the identifier of the poll
     * @param message the result message
     */
    public VoteOnPollOutputData(int pollId, String message){
        this.pollId= pollId;
        this.message= message;
    }
    /** @return the identifier of the poll */
    public int getPollId(){
        return pollId;
    }
    /** @return the result message */
    public String getMessage(){
        return message;
    }
}
