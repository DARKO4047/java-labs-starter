package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {

    private static final String EXPECTED_HEADER = "id;title;category;estimatedHours;status";

    public LoadResult load(Path path) {
        List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Не удалось прочитать файл: " + path, e);
        }

        if (lines.isEmpty() || !EXPECTED_HEADER.equals(lines.get(0))) {
            throw new IllegalArgumentException("Неккоректный заголовок файла");
        }

        List<ProjectTask> taskList = new ArrayList<>();
        List<ValidationError> errorList = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            int lineNumber = i + 1;
            String line = lines.get(i);

            if (line.isEmpty()) {
                continue;
            }

            String[] fields = line.split(";", -1);

            if (fields.length != 5) {
                errorList.add(new ValidationError(lineNumber, "поля", "Ожидалось 5 полей"));
                continue;
            }

            String[] fieldNames = {"id", "title", "category", "estimatedHours", "status"};

            boolean hasEmptyField = false;

            for (int j = 0; j < fields.length; j++) {
                if (fields[j].isBlank()) {
                    errorList.add(new ValidationError(lineNumber, fieldNames[j], "Поле не должно быть пустым"));
                    hasEmptyField = true;
                }
            }

            if (hasEmptyField) {
                continue;
            }

            int estimatedHours;

            try {
                estimatedHours = Integer.parseInt(fields[3]);
            } catch (NumberFormatException e) {
                errorList.add(new ValidationError(lineNumber, "estimatedHours", "Некорректное значение количества часов"));
                continue;
            }

            if (estimatedHours < 0) {
                errorList.add(new ValidationError(lineNumber, "estimatedHours", "Количество часов не может быть отрицательным"));
                continue;
            }

            TaskStatus status;
            try {
                status = TaskStatus.valueOf(fields[4]);
            } catch (IllegalArgumentException e) {
                errorList.add(new ValidationError(lineNumber, "status", "Неизвестный статус: " + fields[4]));
                continue;
            }

            try {
                ProjectTask task = new ProjectTask(fields[0], fields[1], fields[2], estimatedHours, status);
                taskList.add(task);

            } catch (IllegalArgumentException e) {
                String message = e.getMessage();

                if (message == null || message.isBlank()) {
                    message = "Некорректные данные задачи";
                }
                errorList.add(new ValidationError(lineNumber, "record", message));
            }
        }
        return new LoadResult(taskList, errorList);
    }
}