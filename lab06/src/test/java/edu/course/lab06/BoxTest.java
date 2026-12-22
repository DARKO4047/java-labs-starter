package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BoxTest {

    @Test
    void storesAndChangesStringValue() {
        Box<String> box = new Box<>("Первое значение");

        // box.setValue(10);

        assertEquals("Первое значение", box.getValue());

        box.setValue("Новое значение");

        assertEquals("Новое значение", box.getValue());
    }

    @Test
    void storesAndChangesIntegerValue() {
        Box<Integer> box = new Box<>(10);

        assertEquals(10, box.getValue());

        box.setValue(20);

        assertEquals(20, box.getValue());
    }
}