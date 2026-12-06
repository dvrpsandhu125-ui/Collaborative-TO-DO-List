package use_case.manage_attachments.add_attachment;

public interface AddAttachmentOutputBoundary {
    void prepareSuccessView(AddAttachmentOutputData outputData);

    void prepareFailView(String errorMessage);
}

