package edu.course.lab08;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class TextFileProcessorTest {

    @TempDir
    Path tempDir;

    private final TextFileProcessor processor = new TextFileProcessor();

    @Test
    void processSequentiallyCountsValidRecords() throws IOException {
        Path firstFile = tempDir.resolve("первый.txt");
        Path secondFile = tempDir.resolve("второй.txt");

        Files.write(
                firstFile,
                List.of(
                        "Первая запись",
                        "",
                        "   ",
                        "Вторая запись"
                ),
                StandardCharsets.UTF_8
        );

        Files.write(
                secondFile,
                List.of(
                        "Третья запись",
                        "Четвертая запись"
                ),
                StandardCharsets.UTF_8
        );

        List<Path> inputs = new ArrayList<>(
                List.of(firstFile, secondFile)
        );

        List<TaskResult<Integer>> results =
                processor.processSequentially(inputs);

        assertEquals(2, results.size());

        assertTrue(results.get(0).isSuccess());
        assertEquals(2, results.get(0).value());
        assertEquals(0, results.get(0).index());

        assertTrue(results.get(1).isSuccess());
        assertEquals(2, results.get(1).value());
        assertEquals(1, results.get(1).index());

        assertEquals(
                List.of(firstFile, secondFile),
                inputs
        );
    }

    @Test
    void processSequentiallyKeepsOtherResultsWhenFileCannotBeRead() throws IOException {
        Path firstFile = tempDir.resolve("первый.txt");
        Path missingFile = tempDir.resolve("отсутствует.txt");
        Path lastFile = tempDir.resolve("последний.txt");

        Files.write(
                firstFile,
                List.of("Первая запись", "Вторая запись"),
                StandardCharsets.UTF_8
        );

        Files.write(
                lastFile,
                List.of("Третья запись"),
                StandardCharsets.UTF_8
        );

        List<Path> inputs = new ArrayList<>(
                List.of(firstFile, missingFile, lastFile)
        );

        List<TaskResult<Integer>> results =
                processor.processSequentially(inputs);

        assertEquals(3, results.size());

        assertTrue(results.get(0).isSuccess());
        assertEquals(2, results.get(0).value());

        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(1).error() instanceof IOException);

        assertTrue(results.get(2).isSuccess());
        assertEquals(1, results.get(2).value());

        assertEquals(
                List.of(firstFile, missingFile, lastFile),
                inputs
        );
    }

    @Test
    void processConcurrentlyKeepsSuccessfulResultsWhenFileCannotBeRead() throws InterruptedException, IOException {
        Path firstFile = tempDir.resolve("первый.txt");
        Path missingFile = tempDir.resolve("отсутствует.txt");
        Path lastFile = tempDir.resolve("последний.txt");

        Files.write(
                firstFile,
                List.of("Первая запись", "Вторая запись"),
                StandardCharsets.UTF_8
        );

        Files.write(
                lastFile,
                List.of("Третья запись"),
                StandardCharsets.UTF_8
        );

        List<Path> inputs = new ArrayList<>(
                List.of(firstFile, missingFile, lastFile)
        );

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(inputs, executor);

            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(0, results.get(0).index());
            assertEquals(2, results.get(0).value());

            assertFalse(results.get(1).isSuccess());
            assertEquals(1, results.get(1).index());
            assertTrue(results.get(1).error() instanceof IOException);

            assertTrue(results.get(2).isSuccess());
            assertEquals(2, results.get(2).index());
            assertEquals(1, results.get(2).value());

            assertEquals(
                    List.of(firstFile, missingFile, lastFile),
                    inputs
            );

            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
        assertTrue(executor.isShutdown());
    }
}