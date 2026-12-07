package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.vote_on_poll.VoteOnPollOutputBoundary;
import use_case.vote_on_poll.VoteOnPollOutputData;
/**
 * Presents the result of the vote use case by updating the poll view model.
 */
public class VoteOnPollPresenter implements VoteOnPollOutputBoundary {
    private final PollViewModel viewModel;

    public VoteOnPollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }
    /**
     * Updates the view model after a vote has been submitted successfully.
     *
     * @param outputData the result of the vote operation
     */
    @Override
    public void prepareSuccessView(VoteOnPollOutputData outputData){
        viewModel.setMessage(outputData.getMessage());
    }
}
