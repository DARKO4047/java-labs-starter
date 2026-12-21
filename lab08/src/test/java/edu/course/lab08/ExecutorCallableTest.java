package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExecutorCallableTest {

    @Test
    void returnsResultsInSubmissionOrder() throws Exception {
        ExecutorCallable preparationPart = new ExecutorCallable();

        List<Integer> results = preparationPart.execute();

        assertEquals(List.of(10, 20, 30), results);
    }
}