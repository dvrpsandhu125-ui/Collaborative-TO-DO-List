package use_case.manage_attachments.export_group_files;

public interface ExportGroupFilesOutputBoundary {
    void prepareSuccessView(ExportGroupFilesOutputData outputData);

    void prepareFailView(String errorMessage);
}
