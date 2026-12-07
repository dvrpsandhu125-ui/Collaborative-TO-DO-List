package interface_adapters.view_models;

import java.util.List;
/**
 * Stores the state displayed by the availability poll views.
 *
 * Provides information about the current poll and messages
 * that should be displayed to the user.
 */
public class PollViewModel {
    private int pollId;
    private String title;
    private List<String> options;
    private String message;
    private boolean success;
    /** @return the current availability poll */
    public int getPollId() {
        return pollId;
    }
    /**
     * Updates the current poll displayed by the view.
     *
     * @param poll the poll to display
     */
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
    /** @return the current status or feedback message */
    public String getMessage() {
        return message;
    }
    /**
     * Updates the message displayed to the user.
     *
     * @param message the message to display
     */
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
