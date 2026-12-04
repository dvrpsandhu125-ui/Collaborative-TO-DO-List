package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.close_poll.ClosePollOutputBoundary;
import use_case.close_poll.ClosePollOutputData;
import use_case.create_poll.CreatePollOutputData;

public class ClosePollPresenter implements ClosePollOutputBoundary {
    private final PollViewModel viewModel;

    public ClosePollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }

    @Override
    public void prepareSuccessView(ClosePollOutputData outputData) {
        viewModel.setMessage(outputData.getMessage());
    }
}
