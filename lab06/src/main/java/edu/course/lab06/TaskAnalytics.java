package edu.course.lab06;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskAnalytics {

    public static Map<TaskStatus, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<TaskStatus, Integer> result = new HashMap<>();

        for (TaskStatus status : TaskStatus.values()) {
            result.put(status, 0);
        }

        for (ProjectTask task : tasks) {
            TaskStatus status = task.getStatus();

            int count = result.get(status);

            result.put(status, count + 1);
        }

        return result;
    }

    public static Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> result = new HashSet<>();

        for (ProjectTask task : tasks) {
            result.add(task.getCategory());
        }

        return result;
    }

    public static List<ProjectTask> sortByEffortAndId(List<ProjectTask> tasks) {
        List<ProjectTask> result = new ArrayList<>(tasks);

        result.sort(new TaskComparator());

        return result;
    }
}