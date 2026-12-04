package use_case.close_poll;

public class ClosePollOutputData {
    private final int pollId;
    private final String message;

    public ClosePollOutputData(int pollId, String message) {
        this.pollId= pollId;
        this.message= message;
    }

    public int getPollId(){
        return pollId;
    }

    public String getMessage(){
        return message;
    }
}
