
package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    private static final String HEADER = "id;title;category;estimatedHours;status";

    private Path createFile(String fileName, String... lines)
            throws IOException {

        Path file = tempDir.resolve(fileName);
        Files.write(file, Arrays.asList(lines), StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void testLoadCorrectFile() throws IOException {

        Path file = createFile(
                "correct.txt",
                HEADER,
                "T-101;Prepare release;backend;8;TODO",
                "T-102;Write tests;testing;5;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTaskList().size());
        assertTrue(result.getValidationErrorList().isEmpty());

        ProjectTask firstTask = result.getTaskList().get(0);

        assertEquals("T-101", firstTask.getId());
        assertEquals("Prepare release", firstTask.getTitle());
        assertEquals("backend", firstTask.getCategory());
        assertEquals(8, firstTask.getEstimatedHours());
        assertEquals(TaskStatus.TODO, firstTask.getStatus());
    }

    @Test
    void testLoadUnicodeText() throws IOException {

        Path file = createFile(
                "unicode.txt",
                HEADER,
                "T-103;Подготовить релиз;разработка;6;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTaskList().size());
        assertTrue(result.getValidationErrorList().isEmpty());

        ProjectTask task = result.getTaskList().get(0);

        assertEquals("Подготовить релиз", task.getTitle());
        assertEquals("разработка", task.getCategory());
    }

    @Test
    void testLoadEmptyField() throws IOException {

        Path file = createFile(
                "empty-field.txt",
                HEADER,
                "T-104;;backend;5;TODO"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTaskList().isEmpty());
        assertEquals(1, result.getValidationErrorList().size());

        ValidationError error = result.getValidationErrorList().get(0);

        assertEquals(2, error.getLineNumber());
        assertEquals("title", error.getField());
    }

    @Test
    void testLoadInvalidNumber() throws IOException {

        Path file = createFile(
                "invalid-number.txt",
                HEADER,
                "T-105;Prepare release;backend;abc;TODO"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTaskList().isEmpty());
        assertEquals(1, result.getValidationErrorList().size());

        ValidationError error = result.getValidationErrorList().get(0);

        assertEquals("estimatedHours", error.getField());
        assertEquals(2, error.getLineNumber());
    }

    @Test
    void testLoadUnknownStatus() throws IOException {

        Path file = createFile(
                "unknown-status.txt",
                HEADER,
                "T-106;Prepare release;backend;8;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTaskList().isEmpty());
        assertEquals(1, result.getValidationErrorList().size());

        ValidationError error = result.getValidationErrorList().get(0);

        assertEquals("status", error.getField());
        assertEquals(2, error.getLineNumber());
    }

    @Test
    void testLoadIncorrectNumberOfColumns() throws IOException {

        Path file = createFile(
                "incorrect-columns.txt",
                HEADER,
                "T-107;Prepare release;backend;8"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getTaskList().isEmpty());
        assertEquals(1, result.getValidationErrorList().size());

        ValidationError error = result.getValidationErrorList().get(0);

        assertEquals("columns", error.getField());
        assertEquals(2, error.getLineNumber());
    }

    @Test
    void testLoadCorrectAndIncorrectRowsTogether() throws IOException {

        Path file = createFile(
                "mixed.txt",
                HEADER,
                "T-108;Prepare release;backend;8;TODO",
                "T-109;Write tests;testing;abc;IN_PROGRESS",
                "T-110;Finish project;backend;3;DONE"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTaskList().size());
        assertEquals(1, result.getValidationErrorList().size());

        assertEquals("T-108", result.getTaskList().get(0).getId());
        assertEquals("T-110", result.getTaskList().get(1).getId());

        ValidationError error = result.getValidationErrorList().get(0);

        assertEquals(3, error.getLineNumber());
        assertEquals("estimatedHours", error.getField());
    }

    @Test
    void testLoadMissingFile() {

        Path file = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertNotNull(exception.getCause());
        assertTrue(exception.getCause() instanceof IOException);
    }
}
