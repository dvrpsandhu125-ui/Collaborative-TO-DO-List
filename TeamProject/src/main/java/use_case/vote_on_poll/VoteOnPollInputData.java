package use_case.vote_on_poll;

import entity.User;

public class VoteOnPollInputData {
    private final int pollId;
    private final int optionId;
    private final User user;

    public VoteOnPollInputData(int pollId, int optionId, User user) {
        this.pollId= pollId;
        this.optionId= optionId;
        this.user= user;
    }
    public int getPollId(){
            return pollId;
    }

    public int getOptionId(){
        return optionId;
    }

    public User getUser(){
        return user;
    }
}
