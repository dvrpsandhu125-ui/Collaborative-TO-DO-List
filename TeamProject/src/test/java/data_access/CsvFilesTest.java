package data_access;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvFilesTest {

    @TempDir
    Path tempDir;

    private static List<List<String>> roundTrip(List<List<String>> rows) {
        final StringBuilder sb = new StringBuilder();
        for (List<String> row : rows) {
            sb.append(CsvFiles.formatRow(row)).append('\n');
        }
        return CsvFiles.parse(sb.toString());
    }

    @Test
    void plainFieldsTest() {
        final List<List<String>> rows = Arrays.asList(Arrays.asList("a", "b", "c"), Arrays.asList("1", "2", "3"));
        assertEquals(rows, roundTrip(rows));
    }

    @Test
    void commasQuotesAndNewlinesTest() {
        final List<List<String>> rows = Collections.singletonList(
                Arrays.asList("Study, Group", "say \"hi\"", "line1\nline2", " padded "));
        assertEquals(rows, roundTrip(rows));
    }

    @Test
    void emptyFieldsAreKeptTest() {
        final List<List<String>> rows = Collections.singletonList(Arrays.asList("a", "", "c", ""));
        assertEquals(rows, roundTrip(rows));
    }

    @Test
    void unicodeTest() {
        final List<List<String>> rows = Collections.singletonList(Arrays.asList("\u00c9quipe \u2615", "\u65e5\u672c\u8a9e"));
        assertEquals(rows, roundTrip(rows));
    }

    @Test
    void windowsLineEndingsTest() {
        assertEquals(Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("c", "d")),
                CsvFiles.parse("a,b\r\nc,d\r\n"));
    }

    @Test
    void missingFileReadsAsEmptyTest() throws IOException {
        assertTrue(CsvFiles.read(tempDir.resolve("nope.csv")).isEmpty());
    }

    @Test
    void writeThenReadTest() throws IOException {
        final Path file = tempDir.resolve("x.csv");
        final List<List<String>> rows = Arrays.asList(Arrays.asList("id", "name"), Arrays.asList("1", "A, B"));

        CsvFiles.write(file, rows);
        CsvFiles.write(file, rows);          // overwriting works

        assertEquals(rows, CsvFiles.read(file));
    }
}
