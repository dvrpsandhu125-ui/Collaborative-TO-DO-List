package use_case.create_poll;

import java.util.List;

public class CreatePollOutputData {
    private final int pollId;
    private final String title;
    private final List<String> options;

    public CreatePollOutputData(int pollId, String title, List<String> options) {
        this.pollId = pollId;
        this.title= title;
        this.options= options;
    }

    public int getPollId() {
        return pollId;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getOptions(){
        return options;
    }
}
