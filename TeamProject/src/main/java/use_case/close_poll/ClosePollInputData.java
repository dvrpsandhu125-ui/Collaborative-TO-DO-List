package use_case.close_poll;

import entity.User;
import entity.PollOption;

public class ClosePollInputData {
    private final int pollId;
    private final User user;
    private final PollOption selectedOption;

    public ClosePollInputData(int pollId, User user, PollOption selectedOption){
        this.pollId= pollId;
        this.user= user;
        this.selectedOption= selectedOption;
    }

    public int getPollId(){
        return pollId;
    }

    public User getUser(){
        return user;
    }

    public PollOption getSelectedOption(){
        return selectedOption;
    }
}
