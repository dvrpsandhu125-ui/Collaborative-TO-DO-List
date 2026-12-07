package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.create_poll.CreatePollOutputBoundary;
import use_case.create_poll.CreatePollOutputData;
/**
 * Presents the result of the create poll use case by updating
 * the poll view model.
 */
public class CreatePollPresenter implements CreatePollOutputBoundary {
    private PollViewModel viewModel;

    public CreatePollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }
    /**
     * Updates the view model after successful poll creation.
     *
     * @param outputData the information about the created poll
     */
    @Override
    public void prepareSuccessView(CreatePollOutputData outputData) {
        viewModel.setPollId(outputData.getPollId());
        viewModel.setTitle(outputData.getTitle());
        viewModel.setOptions(outputData.getOptions());
        viewModel.setMessage("Poll successfully created!");
        viewModel.setSuccess(true);
    }
    /**
     * Updates the view model with an error message when poll creation fails.
     *
     * @param errorMessage the error message
     */
    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setMessage(errorMessage);
        viewModel.setSuccess(false);
    }
}
