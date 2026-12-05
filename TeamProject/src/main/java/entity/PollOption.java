package entity;

import java.time.LocalDateTime;

public class PollOption {
    private final int optionId;
    private final LocalDateTime dateTime;

    public PollOption(int optionId, LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Date and time cannot be empty");
        }

        this.optionId = optionId;
        this.dateTime = dateTime;
    }

    public int getOptionId() {
        return optionId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
