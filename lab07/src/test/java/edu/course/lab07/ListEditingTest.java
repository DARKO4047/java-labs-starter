package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ListEditingTest {

    @Test
    void processesStringsWithoutChangingOriginalList() {
        List<String> source = new ArrayList<>(
                List.of("java", "", "git", "maven", "api")
        );

        List<String> original = new ArrayList<>(source);

        List<String> result = ListEditing.prepare(source);

        assertEquals(
                List.of("API", "GIT", "JAVA", "MAVEN"),
                result
        );

        assertEquals(original, source);
    }
}