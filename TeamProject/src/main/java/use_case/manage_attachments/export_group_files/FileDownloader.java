package use_case.manage_attachments.export_group_files;

import java.io.IOException;

public interface FileDownloader {
  /**
   * @return the bytes behind the URL. @throws IOException if the file cannot be fetched.
   */
  byte[] download(String url) throws IOException;
}
