package use_case.close_poll;
/**
 * Stores the output information produced after closing an availability poll.
 */
public class ClosePollOutputData {
    private final int pollId;
    private final String message;
    /**
     * Creates the output data for the close poll operation.
     *
     * @param pollId the identifier of the poll
     * @param message the result message
     */
    public ClosePollOutputData(int pollId, String message) {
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
