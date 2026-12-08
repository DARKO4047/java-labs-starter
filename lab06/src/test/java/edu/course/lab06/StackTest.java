package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackTest {

    @Test
    void newStackIsEmpty() {
        Stack<String> stack = new Stack<>();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void pushesPeeksAndPopsStringValues() {
        Stack<String> stack = new Stack<>();

        stack.push("Первый");
        stack.push("Второй");

        assertEquals(2, stack.size());
        assertEquals("Второй", stack.peek());
        assertEquals(2, stack.size());

        assertEquals("Второй", stack.pop());
        assertEquals("Первый", stack.pop());

        assertTrue(stack.isEmpty());
    }

    @Test
    void worksWithIntegerValues() {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.peek());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
        assertEquals(0, stack.size());
    }

    @Test
    void rejectsNullValues() {
        Stack<String> stack = new Stack<>();

        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    @Test
    void popOnEmptyStackThrowsException() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::pop);
    }

    @Test
    void peekOnEmptyStackThrowsException() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void stackIsNotEmptyAfterPush() {
        Stack<String> stack = new Stack<>();

        stack.push("Значение");

        assertFalse(stack.isEmpty());
    }
}