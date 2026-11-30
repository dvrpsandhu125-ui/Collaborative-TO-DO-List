package interface_adapters.presenters;

import interface_adapters.view_models.PollViewModel;
import use_case.create_poll.CreatePollOutputBoundary;
import use_case.create_poll.CreatePollOutputData;

public class CreatePollPresenter implements CreatePollOutputBoundary {
    private final PollViewModel viewModel;

    public CreatePollPresenter(PollViewModel viewModel) {
        this.viewModel= viewModel;
    }

    @Override
    public void prepareSuccessView(CreatePollOutputData outputData) {
        viewModel.setPoll(outputData.getPoll());
        viewModel.setMessage("Poll successfully created!");
    }
}
