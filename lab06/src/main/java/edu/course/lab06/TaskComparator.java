package edu.course.lab06;

import java.util.Comparator;

public class TaskComparator implements Comparator<ProjectTask> {

    @Override
    public int compare(ProjectTask task1, ProjectTask task2) {
        if (task1.getEstimatedHours() < task2.getEstimatedHours()) {
            return -1;
        }

        if (task1.getEstimatedHours() > task2.getEstimatedHours()) {
            return 1;
        }

        return task1.getId().compareTo(task2.getId());
    }
}