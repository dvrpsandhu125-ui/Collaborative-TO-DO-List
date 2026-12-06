package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.create_poll.CreatePollOutputBoundary;
import use_case.create_poll.CreatePollOutputData;

public class CreatePollPresenter implements CreatePollOutputBoundary {
    private PollViewModel viewModel;

    public CreatePollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }

    @Override
    public void prepareSuccessView(CreatePollOutputData outputData) {
        viewModel.setPollId(outputData.getPollId());
        viewModel.setTitle(outputData.getTitle());
        viewModel.setOptions(outputData.getOptions());
        viewModel.setMessage("Poll successfully created!");
        viewModel.setSuccess(true);
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.setMessage(errorMessage);
        viewModel.setSuccess(false);
    }
}
