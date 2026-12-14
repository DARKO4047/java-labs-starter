package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    @Test
    void returnsEmptyResultsForEmptyList() {
        List<ProjectTask> tasks = List.of();

        assertAll(
                () -> assertTrue(
                        DataAnalytics.filterByStatus(tasks, TaskStatus.DONE).isEmpty()
                ),
                () -> assertTrue(
                        DataAnalytics.getSortedCategories(tasks).isEmpty()
                ),
                () -> assertTrue(
                        DataAnalytics.countByCategory(tasks).isEmpty()
                ),
                () -> assertTrue(
                        DataAnalytics.findHighestEstimatedHours(tasks).isEmpty()
                ),
                () -> assertTrue(
                        DataAnalytics.sortByEstimatedHoursAndTitle(tasks).isEmpty()
                )
        );
    }

    @Test
    void processesOneElement() {
        ProjectTask task = new ProjectTask(
                "1",
                "Разработка API",
                "Backend",
                8,
                TaskStatus.DONE
        );

        List<ProjectTask> tasks = List.of(task);

        assertEquals(
                List.of(task),
                DataAnalytics.filterByStatus(tasks, TaskStatus.DONE)
        );

        assertEquals(
                List.of("backend"),
                DataAnalytics.getSortedCategories(tasks)
        );

        assertEquals(
                Map.of("backend", 1L),
                DataAnalytics.countByCategory(tasks)
        );

        assertEquals(
                Optional.of(task),
                DataAnalytics.findHighestEstimatedHours(tasks)
        );

        assertEquals(
                List.of(task),
                DataAnalytics.sortByEstimatedHoursAndTitle(tasks)
        );
    }

    @Test
    void filtersByStatusAndGroupsTasks() {
        ProjectTask first = new ProjectTask(
                "1",
                "Разработка API",
                "Backend",
                8,
                TaskStatus.DONE
        );

        ProjectTask second = new ProjectTask(
                "2",
                "Обработка данных",
                " backend ",
                4,
                TaskStatus.TO_DO
        );

        ProjectTask third = new ProjectTask(
                "3",
                "Тестирование",
                "Testing",
                6,
                TaskStatus.IN_WORK
        );

        List<ProjectTask> tasks = List.of(first, second, third);

        assertEquals(
                List.of(first),
                DataAnalytics.filterByStatus(tasks, TaskStatus.DONE)
        );

        assertEquals(
                List.of(third),
                DataAnalytics.filterByStatus(tasks, TaskStatus.IN_WORK)
        );

        assertEquals(
                List.of("backend", "backend", "testing"),
                DataAnalytics.getSortedCategories(tasks)
        );

        assertEquals(
                Map.of(
                        "backend", 2L,
                        "testing", 1L
                ),
                DataAnalytics.countByCategory(tasks)
        );
    }

    @Test
    void sortsTasksByEstimatedHoursAndTitle() {
        ProjectTask first = new ProjectTask(
                "1",
                "База данных",
                "Backend",
                5,
                TaskStatus.DONE
        );

        ProjectTask second = new ProjectTask(
                "2",
                "Анализ требований",
                "Analysis",
                5,
                TaskStatus.TO_DO
        );

        ProjectTask third = new ProjectTask(
                "3",
                "Тестирование",
                "Testing",
                3,
                TaskStatus.IN_WORK
        );

        List<ProjectTask> tasks = List.of(first, second, third);

        assertEquals(
                List.of(third, second, first),
                DataAnalytics.sortByEstimatedHoursAndTitle(tasks)
        );
    }

    @Test
    void findsTaskWithHighestEstimatedHours() {
        ProjectTask first = new ProjectTask(
                "1",
                "Разработка API",
                "Backend",
                7,
                TaskStatus.DONE
        );

        ProjectTask second = new ProjectTask(
                "2",
                "Тестирование",
                "Testing",
                12,
                TaskStatus.IN_WORK
        );

        List<ProjectTask> tasks = List.of(first, second);

        assertEquals(
                Optional.of(second),
                DataAnalytics.findHighestEstimatedHours(tasks)
        );
    }

    @Test
    void returnsEmptyOptionalWhenThereAreNoTasks() {
        List<ProjectTask> tasks = List.of();

        Optional<ProjectTask> result =
                DataAnalytics.findHighestEstimatedHours(tasks);

        assertTrue(result.isEmpty());
    }

    @Test
    void doesNotChangeInputList() {
        List<ProjectTask> tasks = new ArrayList<>(List.of(
                new ProjectTask(
                        "1",
                        "Разработка API",
                        "Backend",
                        8,
                        TaskStatus.DONE
                ),
                new ProjectTask(
                        "2",
                        "Тестирование",
                        "Testing",
                        5,
                        TaskStatus.TO_DO
                )
        ));

        List<ProjectTask> original = new ArrayList<>(tasks);

        DataAnalytics.filterByStatus(tasks, TaskStatus.DONE);
        DataAnalytics.getSortedCategories(tasks);
        DataAnalytics.countByCategory(tasks);
        DataAnalytics.findHighestEstimatedHours(tasks);
        DataAnalytics.sortByEstimatedHoursAndTitle(tasks);
        DataAnalytics.topNCategories(tasks, 2);

        assertEquals(original, tasks);
    }

    @Test
    void returnsTopCategories() {
        List<ProjectTask> tasks = List.of(
                new ProjectTask(
                        "1",
                        "Разработка",
                        "Backend",
                        8,
                        TaskStatus.DONE
                ),
                new ProjectTask(
                        "2",
                        "Разработка API",
                        "Backend",
                        6,
                        TaskStatus.TO_DO
                ),
                new ProjectTask(
                        "3",
                        "Тестирование",
                        "Testing",
                        5,
                        TaskStatus.DONE
                ),
                new ProjectTask(
                        "4",
                        "Проверка",
                        "Testing",
                        4,
                        TaskStatus.IN_WORK
                ),
                new ProjectTask(
                        "5",
                        "Документация",
                        "Documentation",
                        3,
                        TaskStatus.TO_DO
                )
        );

        assertEquals(
                List.of(
                        Map.entry("backend", 2L),
                        Map.entry("testing", 2L)
                ),
                DataAnalytics.topNCategories(tasks, 2)
        );
    }
}