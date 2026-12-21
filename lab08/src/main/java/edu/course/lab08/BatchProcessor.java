package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/** Учебный каркас: оба метода реализует студент в ЛР 8. */
public final class BatchProcessor<T, R> {
    public List<TaskResult<R>> processSequentially(List<T> inputs, TaskFunction<T, R> function) {
        List<TaskResult<R>> results = new ArrayList<>();

        for (int i = 0; i < inputs.size(); i++) {
            try {
                R value = function.apply(inputs.get(i));
                results.add(TaskResult.success(i, value));

            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
                results.add(TaskResult.failure(i, error));
                break;

            } catch (Exception error) {
                results.add(TaskResult.failure(i, error));
            }
        }
        return results;
    }

    public List<TaskResult<R>> processConcurrently(List<T> inputs, TaskFunction<T, R> function, ExecutorService executor) throws InterruptedException {
        List<Future<R>> futures = new ArrayList<>();

        for (T input : inputs) {
            Callable<R> task = () -> function.apply(input);
            futures.add(executor.submit(task));
        }

        List<TaskResult<R>> results = new ArrayList<>();
        for (int i = 0; i < futures.size(); i++) {
            try {
                R value = futures.get(i).get();
                results.add(TaskResult.success(i, value));
            } catch (ExecutionException error) {
                Throwable cause = error.getCause();
                if (cause instanceof Exception) {
                    results.add(TaskResult.failure(i, (Exception) cause));
                } else {
                    results.add(TaskResult.failure(i, new RuntimeException(cause)));
                }
            }
        }
        return results;
    }
}
