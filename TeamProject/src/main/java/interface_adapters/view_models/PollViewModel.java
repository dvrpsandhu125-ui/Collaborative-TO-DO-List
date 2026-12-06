package interface_adapters.view_models;

import java.util.List;

public class PollViewModel {
    private int pollId;
    private String title;
    private List<String> options;
    private String message;
    private boolean success;

    public int getPollId() {
        return pollId;
    }

    public void setPollId(int poll){
        this.pollId = pollId;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title= title;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message){
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
