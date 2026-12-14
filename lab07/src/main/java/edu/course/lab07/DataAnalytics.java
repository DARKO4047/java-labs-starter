package edu.course.lab07;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {

    private DataAnalytics() {
    }

    public static List<ProjectTask> filterByStatus(List<ProjectTask> tasks, TaskStatus status) {
        return tasks.stream().filter(task -> task.getStatus() == status).toList();
    }

    public static List<String> getSortedCategories(List<ProjectTask> tasks) {
        return tasks.stream()
                .map(task -> task.getCategory().trim().toLowerCase())
                .filter(category -> !category.isEmpty())
                .sorted((category1, category2) -> category1.compareTo(category2))
                .toList();
    }

    public static Map<String, Long> countByCategory(List<ProjectTask> tasks) {
        return tasks.stream()
                .map(task -> task.getCategory().trim().toLowerCase())
                .filter(category -> !category.isEmpty())
                .collect(Collectors.groupingBy(category -> category, Collectors.counting()));
    }

    public static Optional<ProjectTask> findHighestEstimatedHours(List<ProjectTask> tasks) {
        return tasks.stream()
                .max((task1, task2) -> {
                    if (task1.getEstimatedHours() > task2.getEstimatedHours()) {
                        return 1;
                    }

                    if (task1.getEstimatedHours() < task2.getEstimatedHours()) {
                        return -1;
                    }

                    return 0;
                });
    }

    public static List<ProjectTask> sortByEstimatedHoursAndTitle(List<ProjectTask> tasks) {
        return tasks.stream()
                .sorted((task1, task2) -> {

                    if (task1.getEstimatedHours() < task2.getEstimatedHours()) {
                        return -1;
                    }

                    if (task1.getEstimatedHours() > task2.getEstimatedHours()) {
                        return 1;
                    }

                    String title1 = task1.getTitle().trim().toLowerCase();
                    String title2 = task2.getTitle().trim().toLowerCase();

                    return title1.compareTo(title2);
                }).toList();
    }

    public static List<Map.Entry<String, Long>> topNCategories(List<ProjectTask> tasks, int limit) {
        if (limit <= 0) {
            return List.of();
        }

        return countByCategory(tasks).entrySet().stream()
                .sorted((entry1, entry2) -> {

                    if (entry1.getValue() < entry2.getValue()) {
                        return 1;
                    }

                    if (entry1.getValue() > entry2.getValue()) {
                        return -1;
                    }

                    return entry1.getKey().compareTo(entry2.getKey());
                })
                .limit(limit)
                .toList();
    }
}