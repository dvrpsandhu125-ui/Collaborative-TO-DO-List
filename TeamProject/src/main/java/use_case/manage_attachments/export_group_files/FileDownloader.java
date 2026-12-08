package use_case.manage_attachments.export_group_files;

import java.io.IOException;

/**
 * Defines a gateway for downloading files from a URL.
 */
public interface FileDownloader {
  /**
   * Downloads the contents of a file from the specified URL.
   *
   * @param url the URL of the file to download
   * @return the bytes contained in the downloaded file
   * @throws IOException if the file cannot be fetched
   */
  byte[] download(String url) throws IOException;
}
