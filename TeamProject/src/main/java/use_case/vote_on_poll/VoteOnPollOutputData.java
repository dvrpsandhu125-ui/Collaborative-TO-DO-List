package use_case.vote_on_poll;

public class VoteOnPollOutputData {
    private final int pollId;
    private final String message;

    public VoteOnPollOutputData(int pollId, String message){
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
