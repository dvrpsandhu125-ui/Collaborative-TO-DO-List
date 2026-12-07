package data_access;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import use_case.manage_attachments.export_group_files.FileDownloader;

/**
 * Downloads files from remote URLs using an HTTP client.
 *
 * <p>Supports connection timeouts, request timeouts, and HTTP redirects.
 */
public class HttpFileDownloader implements FileDownloader {
  private final HttpClient client = HttpClient.newBuilder()
      .connectTimeout(Duration.ofSeconds(10))
      .followRedirects(HttpClient.Redirect.NORMAL)
      .build();

  /**
   * Downloads the contents of a file from the specified URL.
   *
   * @param url the URL of the file to download
   * @return the downloaded file contents as a byte array
   * @throws IOException if the download fails, is interrupted,
   *     or the URL is invalid
   */
  @Override
  public byte[] download(String url) throws IOException {
    try {
      final HttpRequest request = HttpRequest.newBuilder(URI.create(url))
          .timeout(Duration.ofSeconds(60))
          .GET()
          .build();
      final HttpResponse<byte[]> response = client.send(request,
          HttpResponse.BodyHandlers.ofByteArray());
      if (response.statusCode() != 200) {
        throw new IOException("HTTP " + response.statusCode() + " for " + url);
      }
      return response.body();
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IOException("Download interrupted", e);
    } catch (IllegalArgumentException e) {
      throw new IOException("Bad URL: " + url, e);
    }
  }
}