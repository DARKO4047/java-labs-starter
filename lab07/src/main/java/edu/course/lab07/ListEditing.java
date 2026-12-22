package edu.course.lab07;

import java.util.List;

public class ListEditing {

    public static List<String> prepare(List<String> source) {

        return source.stream().filter(value -> !value.isEmpty())
                .map(value -> value.toUpperCase())
                .sorted((value1, value2) -> {
                    if (value1.length() > value2.length()) {
                        return 1;
                    }

                    if (value1.length() < value2.length()) {
                        return -1;
                    }

                    return value1.compareTo(value2);
                })
                .toList();
    }
}