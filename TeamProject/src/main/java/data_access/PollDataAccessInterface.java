package data_access;

import entity.AvailabilityPoll;
import java.util.List;

public interface PollDataAccessInterface {
    void save(AvailabilityPoll poll);
    AvailabilityPoll get(int pollId);
    List<AvailabilityPoll> getAll();
}
