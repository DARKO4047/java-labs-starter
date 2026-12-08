package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaskAnalyticsTest {

    @Test
    void countsTasksByStatus() {
        List<ProjectTask> tasks = new ArrayList<>(Arrays.asList(
                new ProjectTask("3", "Первая задача", "Разработка", 5, TaskStatus.TO_DO),
                new ProjectTask("1", "Вторая задача", "Тестирование", 2, TaskStatus.IN_WORK),
                new ProjectTask("2", "Третья задача", "Разработка", 2, TaskStatus.TO_DO)
        ));

        Map<TaskStatus, Integer> result = TaskAnalytics.countByStatus(tasks);

        assertEquals(2, result.get(TaskStatus.TO_DO));
        assertEquals(1, result.get(TaskStatus.IN_WORK));
        assertEquals(0, result.get(TaskStatus.DONE));
    }

    @Test
    void returnsUniqueCategories() {
        List<ProjectTask> tasks = new ArrayList<>(Arrays.asList(
                new ProjectTask("1", "Первая задача", "Разработка", 2, TaskStatus.TO_DO),
                new ProjectTask("2", "Вторая задача", "Тестирование", 3, TaskStatus.IN_WORK),
                new ProjectTask("3", "Третья задача", "Разработка", 5, TaskStatus.DONE)
        ));

        Set<String> expected = new HashSet<>(Arrays.asList(
                "Разработка",
                "Тестирование"
        ));

        assertEquals(expected, TaskAnalytics.uniqueCategories(tasks));
    }

    @Test
    void sortsTasksByEffortAndIdWithoutChangingOriginalList() {
        List<ProjectTask> tasks = new ArrayList<>(Arrays.asList(
                new ProjectTask("3", "Первая задача", "Разработка", 5, TaskStatus.TO_DO),
                new ProjectTask("1", "Вторая задача", "Тестирование", 2, TaskStatus.IN_WORK),
                new ProjectTask("2", "Третья задача", "Разработка", 2, TaskStatus.TO_DO)
        ));

        List<ProjectTask> result = TaskAnalytics.sortByEffortAndId(tasks);

        assertEquals("1", result.get(0).getId());
        assertEquals("2", result.get(1).getId());
        assertEquals("3", result.get(2).getId());

        assertEquals("3", tasks.get(0).getId());
        assertEquals("1", tasks.get(1).getId());
        assertEquals("2", tasks.get(2).getId());
    }
}