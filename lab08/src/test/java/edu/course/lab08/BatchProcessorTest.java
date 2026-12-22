package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor =
            new BatchProcessor<>();

    @Test
    void processSequentiallyReturnsEmptyListForEmptyInput() {
        List<TaskResult<Integer>> results = processor.processSequentially(
                List.of(),
                value -> value
        );

        assertTrue(results.isEmpty());
    }

    @Test
    void processSequentiallyReturnsSuccessfulResults() {
        List<Integer> inputs = List.of(1, 2, 3);

        List<TaskResult<Integer>> results = processor.processSequentially(
                inputs,
                value -> value * 10
        );

        assertEquals(3, results.size());

        for (int i = 0; i < results.size(); i++) {
            assertTrue(results.get(i).isSuccess());
            assertEquals(i, results.get(i).index());
            assertEquals((i + 1) * 10, results.get(i).value());
        }
    }

    @Test
    void processSequentiallyKeepsSuccessfulResultsWhenOneTaskFails() {
        List<Integer> inputs = new ArrayList<>(List.of(1, 2, 3));

        List<TaskResult<Integer>> results = processor.processSequentially(
                inputs,
                value -> {
                    if (value == 2) {
                        throw new IOException("Ошибка обработки элемента");
                    }

                    return value * 10;
                }
        );

        assertEquals(List.of(1, 2, 3), inputs);
        assertEquals(3, results.size());

        assertTrue(results.get(0).isSuccess());
        assertEquals(10, results.get(0).value());

        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(1).error() instanceof IOException);

        assertTrue(results.get(2).isSuccess());
        assertEquals(30, results.get(2).value());
    }

    @Test
    void processSequentiallyStopsAfterInterruption() {
        Thread.interrupted();

        AtomicInteger calls = new AtomicInteger();

        try {
            List<TaskResult<Integer>> results = processor.processSequentially(
                    List.of(1, 2, 3),
                    value -> {
                        calls.incrementAndGet();
                        throw new InterruptedException("Обработка прервана");
                    }
            );

            assertEquals(1, results.size());
            assertFalse(results.get(0).isSuccess());
            assertTrue(results.get(0).error() instanceof InterruptedException);
            assertEquals(1, calls.get());
            assertTrue(Thread.currentThread().isInterrupted());

        } finally {
            Thread.interrupted();
        }
    }

    @Test
    void processConcurrentlyReturnsEmptyListForEmptyInput() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(),
                    value -> value,
                    executor
            );

            assertTrue(results.isEmpty());
            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
        assertTrue(executor.isShutdown());
    }

    @Test
    void processConcurrentlyPreservesInputOrder() throws Exception {
        List<Integer> inputs = List.of(1, 2, 3);

        CountDownLatch otherTasksFinished = new CountDownLatch(2);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    inputs,
                    value -> {
                        if (value == 1) {
                            boolean completed = otherTasksFinished.await(
                                    5,
                                    TimeUnit.SECONDS
                            );

                            if (!completed) {
                                throw new IllegalStateException(
                                        "Задачи не завершились"
                                );
                            }
                        } else {
                            otherTasksFinished.countDown();
                        }

                        return value * 10;
                    },
                    executor
            );

            assertEquals(3, results.size());

            for (int i = 0; i < results.size(); i++) {
                assertTrue(results.get(i).isSuccess());
                assertEquals(i, results.get(i).index());
                assertEquals((i + 1) * 10, results.get(i).value());
            }

            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
    }

    @Test
    void processConcurrentlyKeepsSuccessfulResultsWhenOneTaskFails() throws InterruptedException {
        List<Integer> inputs = new ArrayList<>(List.of(1, 2, 3));

        ExecutorService executor = Executors.newFixedThreadPool(2);

        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    inputs,
                    value -> {
                        if (value == 2) {
                            throw new IOException("Ошибка обработки элемента");
                        }

                        return value * 10;
                    },
                    executor
            );

            assertEquals(List.of(1, 2, 3), inputs);
            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(10, results.get(0).value());

            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(1).error() instanceof IOException);

            assertTrue(results.get(2).isSuccess());
            assertEquals(30, results.get(2).value());

            assertFalse(executor.isShutdown());

        } finally {
            executor.shutdown();
        }

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
        assertTrue(executor.isShutdown());
    }

    @Test
    void processConcurrentlyPropagatesInterruption() throws Exception {
        CountDownLatch taskStarted = new CountDownLatch(1);
        CountDownLatch releaseTask = new CountDownLatch(1);

        ExecutorService executor = Executors.newFixedThreadPool(1);

        AtomicReference<InterruptedException> interruption =
                new AtomicReference<>();

        Thread caller = new Thread(() -> {
            try {
                processor.processConcurrently(
                        List.of(1),
                        value -> {
                            taskStarted.countDown();
                            releaseTask.await();
                            return value;
                        },
                        executor
                );

            } catch (InterruptedException error) {
                interruption.set(error);
            }
        });

        try {
            caller.start();

            assertTrue(taskStarted.await(5, TimeUnit.SECONDS));

            caller.interrupt();
            caller.join(5000);

            assertFalse(caller.isAlive());
            assertNotNull(interruption.get());
            assertFalse(executor.isShutdown());

        } finally {
            releaseTask.countDown();
            executor.shutdown();

            if (caller.isAlive()) {
                caller.interrupt();
                caller.join(5000);
            }
        }

        assertTrue(executor.awaitTermination(5, TimeUnit.SECONDS));
    }
}