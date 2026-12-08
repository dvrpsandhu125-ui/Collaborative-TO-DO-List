package data_access;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Provides utility methods for reading, writing, and formatting CSV files.
 *
 * <p>Supports fields containing quotes, commas, and newlines.
 */
public final class CsvFiles {

  /**
   * Prevents instantiation of this utility class.
   */
  private CsvFiles() {
  }

  /**
   * Formats a list of fields into a CSV row.
   *
   * @param fields the fields to format
   * @return the formatted CSV row
   */
  public static String formatRow(List<String> fields) {
    final StringBuilder sb = new StringBuilder();
    for (int i = 0; i < fields.size(); i++) {
      if (i > 0) {
        sb.append(',');
      }
      sb.append(escape(fields.get(i)));
    }
    return sb.toString();
  }

  /**
   * Escapes special characters in a CSV field.
   *
   * @param field the field to escape
   * @return the escaped field
   */
  private static String escape(String field) {
    final String value = field == null ? "" : field;
    final boolean needsQuotes = value.contains(",") || value.contains("\"") || value.contains("\n")
        || value.contains("\r") || value.startsWith(" ") || value.endsWith(" ");
    return needsQuotes ? "\"" + value.replace("\"", "\"\"") + "\"" : value;
  }

  /**
   * Parses CSV content into a list of rows.
   *
   * <p>Handles quoted fields, escaped quotes, commas, and newlines.
   *
   * @param content the CSV content to parse
   * @return a list of rows containing the parsed fields
   */
  public static List<List<String>> parse(String content) {
    final List<List<String>> rows = new ArrayList<>();
    List<String> row = new ArrayList<>();
    final StringBuilder field = new StringBuilder();
    boolean inQuotes = false;
    boolean rowHasContent = false;

    for (int i = 0; i < content.length(); i++) {
      final char c = content.charAt(i);
      if (inQuotes) {
        if (c == '"') {
          if (i + 1 < content.length() && content.charAt(i + 1) == '"') {
            field.append('"');
            i++;
          } else {
            inQuotes = false;
          }
        } else {
          field.append(c);
        }
      } else if (c == '"') {
        inQuotes = true;
        rowHasContent = true;
      } else if (c == ',') {
        row.add(field.toString());
        field.setLength(0);
        rowHasContent = true;
      } else if (c == '\n' || c == '\r') {
        if (c == '\r' && i + 1 < content.length() && content.charAt(i + 1) == '\n') {
          i++;
        }
        if (rowHasContent || !field.isEmpty()) {
          row.add(field.toString());
          rows.add(row);
        }
        row = new ArrayList<>();
        field.setLength(0);
        rowHasContent = false;
      } else {
        field.append(c);
        rowHasContent = true;
      }
    }
    if (rowHasContent || !field.isEmpty()) {
      row.add(field.toString());
      rows.add(row);
    }
    return rows;
  }

  /**
   * Reads and parses the contents of a CSV file.
   *
   * @param path the path to the CSV file
   * @return the rows of the file, or an empty list if the file does not exist
   * @throws IOException if an error occurs while reading the file
   */
  public static List<List<String>> read(Path path) throws IOException {
    if (!Files.exists(path)) {
      return new ArrayList<>();
    }
    return parse(new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
  }

  /**
   * Writes the specified rows to a CSV file.
   *
   * <p>Writes to a temporary file before replacing the target file
   * to reduce the risk of incomplete writes.
   *
   * @param path the path to the destination CSV file
   * @param rows the rows to write
   * @throws IOException if an error occurs while writing or moving the file
   */
  public static void write(Path path, List<List<String>> rows) throws IOException {
    final StringBuilder sb = new StringBuilder();
    for (List<String> row : rows) {
      sb.append(formatRow(row)).append('\n');
    }
    final Path absolute = path.toAbsolutePath();
    final Path temp = Files.createTempFile(absolute.getParent(), "csv-", ".tmp");
    try {
      Files.write(temp, sb.toString().getBytes(StandardCharsets.UTF_8));
      try {
        Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING,
            StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException e) {
        Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING);
      }
    } finally {
      Files.deleteIfExists(temp);
    }
  }
}