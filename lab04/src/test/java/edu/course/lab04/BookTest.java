package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void booksWithSameIsbnAreEqual() {
        Book firstBook = new Book("123456", "Java");
        Book secondBook = new Book("123456", "Programming");

        assertNotSame(firstBook, secondBook);
        assertEquals(firstBook, secondBook);
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book firstBook = new Book("123456", "Java");
        Book secondBook = new Book("654321", "Java");

        assertNotEquals(firstBook, secondBook);
    }

    @Test
    void equalBooksHaveSameHashCode() {
        Book firstBook = new Book("123456", "Java");
        Book secondBook = new Book("123456", "Programming");

        assertEquals(firstBook.hashCode(), secondBook.hashCode());
    }

    @Test
    void hashMapFindsBookByAnotherEqualInstance() {
        HashMap<Book, String> books = new HashMap<>();

        Book firstBook = new Book("123456", "Java");
        Book secondBook = new Book("123456", "Programming");

        books.put(firstBook, "Книга найдена");

        assertEquals("Книга найдена", books.get(secondBook));
        assertTrue(books.containsKey(secondBook));
        assertEquals(1, books.size());
    }

    @Test
    void equalsReturnsFalseForNull() {
        Book book = new Book("123456", "Java");

        assertFalse(book.equals(null));
    }

    @Test
    void equalsReturnsFalseForAnotherType() {
        Book book = new Book("123456", "Java");

        assertFalse(book.equals("123456"));
    }

    @Test
    void constructorRejectsNullOrEmptyIsbn() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book(null, "Java"));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("", "Java"));
    }

    @Test
    void constructorRejectsNullOrEmptyTitle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Book("123456", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Book("123456", ""));
    }
}