package use_case.create_poll;

import entity.AvailabilityPoll;

public class CreatePollOutputData {
    private final int pollId;
    private final AvailabilityPoll poll;

    public CreatePollOutputData(int pollId, AvailabilityPoll poll) {
        this.pollId = pollId;
        this.poll = poll;
    }

    public int getPollId() {
        return pollId;
    }

    public AvailabilityPoll getPoll() {
        return poll;
    }
}
