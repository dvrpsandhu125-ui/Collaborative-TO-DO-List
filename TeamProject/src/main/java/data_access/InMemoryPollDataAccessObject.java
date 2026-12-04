package data_access;

import entity.AvailabilityPoll;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class InMemoryPollDataAccessObject implements PollDataAccessInterface {
    private final Map<Integer, AvailabilityPoll> polls = new HashMap<>();
    private int nextPollId= 1;

    @Override
    public int generatePollId() {
        while (polls.containsKey(nextPollId)) {
            nextPollId++;
        }
        return nextPollId++;
    }

    @Override
    public AvailabilityPoll get(int pollId) {
        return polls.get(pollId);
    }

    @Override
    public void save(AvailabilityPoll poll) {
        polls.put(poll.getPollId(), poll);
    }

    @Override
    public List<AvailabilityPoll> getAll(){
        return new ArrayList<>(polls.values());
    }
}
