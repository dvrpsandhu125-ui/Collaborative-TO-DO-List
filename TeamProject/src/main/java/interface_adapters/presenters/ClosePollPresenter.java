package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.close_poll.ClosePollOutputBoundary;
import use_case.close_poll.ClosePollOutputData;
import use_case.create_poll.CreatePollOutputData;
/**
 * Presents the result of the close poll use case by updating the poll view model.
 */
public class ClosePollPresenter implements ClosePollOutputBoundary {
    private final PollViewModel viewModel;

    public ClosePollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }
    /**
     * Updates the view model after a poll has been closed successfully.
     *
     * @param outputData the result of the close poll operation
     */
    @Override
    public void prepareSuccessView(ClosePollOutputData outputData) {
        viewModel.setMessage(outputData.getMessage());
    }
}
