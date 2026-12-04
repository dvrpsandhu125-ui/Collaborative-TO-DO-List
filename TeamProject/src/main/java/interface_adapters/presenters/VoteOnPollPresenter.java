package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.vote_on_poll.VoteOnPollOutputBoundary;
import use_case.vote_on_poll.VoteOnPollOutputData;

public class VoteOnPollPresenter implements VoteOnPollOutputBoundary {
    private final PollViewModel viewModel;

    public VoteOnPollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }

    @Override
    public void prepareSuccessView(VoteOnPollOutputData outputData){
        viewModel.setMessage(outputData.getMessage());
    }
}
