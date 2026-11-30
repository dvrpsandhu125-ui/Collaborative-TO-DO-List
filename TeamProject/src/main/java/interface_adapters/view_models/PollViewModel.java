package interface_adapters.view_models;

import entity.AvailabilityPoll;

public class PollViewModel {
    private AvailabilityPoll poll;
    private String message;

    public AvailabilityPoll getPoll() {
        return poll;
    }

    public void setPoll(AvailabilityPoll poll){
        this.poll = poll;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message){
        this.message = message;
    }
}
