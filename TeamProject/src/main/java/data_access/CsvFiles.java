package data_access;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Minimal CSV reading and writing (quotes, commas and new lines inside fields are handled). */
public final class CsvFiles {

    private CsvFiles() { }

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

    private static String escape(String field) {
        final String value = field == null ? "" : field;
        final boolean needsQuotes = value.contains(",") || value.contains("\"") || value.contains("\n")
                || value.contains("\r") || value.startsWith(" ") || value.endsWith(" ");
        return needsQuotes ? "\"" + value.replace("\"", "\"\"") + "\"" : value;
    }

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
                if (rowHasContent || field.length() > 0) {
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
        if (rowHasContent || field.length() > 0) {
            row.add(field.toString());
            rows.add(row);
        }
        return rows;
    }

    /** @return the rows of the file, or an empty list if the file does not exist yet. */
    public static List<List<String>> read(Path path) throws IOException {
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }
        return parse(new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
    }

    /** Writes to a temporary file first, then replaces the target, so a crash cannot leave half a file. */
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
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
