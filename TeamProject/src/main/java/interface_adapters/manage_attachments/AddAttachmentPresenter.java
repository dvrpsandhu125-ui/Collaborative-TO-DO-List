package interface_adapters.manage_attachments;

import use_case.manage_attachments.add_attachment.AddAttachmentOutputBoundary;
import use_case.manage_attachments.add_attachment.AddAttachmentOutputData;

public class AddAttachmentPresenter implements AddAttachmentOutputBoundary {
    private final AttachmentViewModel viewModel;

    public AddAttachmentPresenter(AttachmentViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(AddAttachmentOutputData outputData) {
        final AttachmentState state = viewModel.getState();
        state.getRows().add(new AttachmentState.Row(outputData.getFileName(), outputData.getUrl()));
        state.setMessage("Attached " + outputData.getFileName() + ".", false);
        viewModel.fireStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        viewModel.getState().setMessage(errorMessage, true);
        viewModel.fireStateChanged();
    }
}
