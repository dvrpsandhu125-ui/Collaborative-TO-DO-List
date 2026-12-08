package interface_adapters.poll.presenters;

import use_case.close_poll.ClosePollOutputBoundary;
import use_case.close_poll.ClosePollOutputData;

/**
 * Presents the result of the close poll use case by updating the poll view model.
 */
public class ClosePollPresenter implements ClosePollOutputBoundary {
  private final PollViewModel viewModel;

  /**
   * Creates a ClosePollPresenter.
   *
   * @param viewModel the view model used to display poll information
   */
  public ClosePollPresenter(PollViewModel viewModel) {
    this.viewModel = viewModel;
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