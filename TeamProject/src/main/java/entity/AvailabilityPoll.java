package entity;

import java.util.ArrayList;
import java.util.List;

public class AvailabilityPoll {
    private final int pollId;
    private final Task task;
    private final User creator;
    private final List<PollOption> options;
    private boolean closed;
    private final List<AvailabilityVote> votes;
    private PollOption confirmedOption;
    private final String title;

    public AvailabilityPoll(int pollId, String title, Task task, User creator) {
        if (task == null || creator == null) {
            throw new IllegalArgumentException("Task and creator cannot be Null.");
        }

        this.pollId = pollId;
        this.title = title;
        this.task = task;
        this.creator = creator;
        this.options = new ArrayList<>();
        this.closed= false;
        this.votes = new ArrayList<>();
        this.confirmedOption = null;
    }

    public int getPollId() {
        return pollId;
    }

    public String getTitle(){
        return title;
    }

    public Task getTask() {
        return task;
    }

    public User getCreator() {
        return creator;
    }

    public List<PollOption> getOptions() {
        return new ArrayList<>(options);
    }

    public boolean isClosed() {
        return closed;
    }

    public PollOption getConfirmedOption() {
        return confirmedOption;
    }

    public void addOption(PollOption option) {
        if (closed) {
            throw new IllegalStateException("Poll is closed.");
        }

        if (option == null) {
            throw new IllegalArgumentException("Option cannot be null.");
        }

        options.add(option);
    }

    public void closePoll(User user) {
        validateCanClose(user);
        closed = true;
    }

    private void validateCanClose(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be Null.");
        }

        if (!creator.getName().equals(user.getName())) {
            throw new IllegalArgumentException("Only the poll creator can close the poll.");
        }

        if (options.size() < 2) {
            throw new IllegalArgumentException("A poll must have at least two options.");
        }
    }

    public void confirmOption(User user, PollOption selectedOption) {
        if (closed) {
            throw new IllegalStateException("Poll is already closed.");
        }

        if (user == null || selectedOption == null) {
            throw new IllegalArgumentException("Selected option and user cannot be null.");
        }

        if (!creator.getName().equals(user.getName())) {
            throw new IllegalArgumentException("Only the poll creator can confirm an option.");
        }

        if (!options.contains(selectedOption)) {
            throw new IllegalArgumentException("Selected Option does not belong to this poll.");
        }

        validateCanClose(user);

        confirmedOption = selectedOption;
        task.setScheduledDateTime(selectedOption.getDateTime());
        closed= true;
    }

    public void submitVote(User user, PollOption option) {
        if (closed) {
            throw new IllegalStateException("Poll is closed.");
        }

        if (user == null || option == null) {
            throw new IllegalArgumentException("Option and user cannot be null.");
        }

        if (!options.contains(option)) {
            throw new IllegalArgumentException("Option does not belong to this poll");
        }

        votes.removeIf(vote ->
                vote.getUser().getName().equals(user.getName())
        );

        votes.add(new AvailabilityVote(user, option));
    }

    public PollOption getUserVote(User user){
        for (AvailabilityVote vote: votes){
            if (vote.getUser().getName().equals(user.getName())){
                return vote.getOption();
            }
        }
        return null;
    }

    public int getVoteCount(PollOption option) {
        if (option == null || !options.contains(option)) {
            throw new IllegalArgumentException("Invalid poll option");
        }

        int count = 0;

        for (AvailabilityVote vote : votes) {
            if (vote.getOption().getOptionId() == option.getOptionId()) {
                count ++;
            }
        }
        return count;
    }

    public List<AvailabilityVote> getVotes() {
        return new ArrayList<>(votes);
    }
}
