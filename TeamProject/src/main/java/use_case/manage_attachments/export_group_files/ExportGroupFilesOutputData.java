package use_case.manage_attachments.export_group_files;

public class ExportGroupFilesOutputData {
    private final String destinationPath;
    private final int exportedCount;
    private final int skippedCount;

    public ExportGroupFilesOutputData(String destinationPath, int exportedCount, int skippedCount) {
        this.destinationPath = destinationPath;
        this.exportedCount = exportedCount;
        this.skippedCount = skippedCount;
    }

    public String getDestinationPath() { return destinationPath; }
    public int getExportedCount() { return exportedCount; }
    public int getSkippedCount() { return skippedCount; }
}

