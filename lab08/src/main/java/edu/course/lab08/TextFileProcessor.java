package edu.course.lab08;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;

public final class TextFileProcessor {
    private final BatchProcessor<Path, Integer> batchProcessor =
            new BatchProcessor<>();

    public List<TaskResult<Integer>> processSequentially(List<Path> files) {
        return batchProcessor.processSequentially(files, path -> countValidRecords(path));
    }

    public List<TaskResult<Integer>> processConcurrently(List<Path> files, ExecutorService executor) throws InterruptedException {
        return batchProcessor.processConcurrently(files, path -> countValidRecords(path), executor);
    }

    private int countValidRecords(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

        int count = 0;

        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }
}