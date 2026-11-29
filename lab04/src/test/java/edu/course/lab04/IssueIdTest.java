package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueIdTest {

    @Test
    void twoIdsWithSameValuesAreEqual() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        assertNotSame(firstId, secondId);
        assertEquals(firstId, secondId);
    }

    @Test
    void idsWithDifferentProjectCodesAreNotEqual() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("PYTHON", 10);

        assertNotEquals(firstId, secondId);
    }

    @Test
    void idsWithDifferentNumbersAreNotEqual() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 20);

        assertNotEquals(firstId, secondId);
    }

    @Test
    void equalIdsHaveSameHashCode() {
        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        assertEquals(firstId.hashCode(), secondId.hashCode());
    }

    @Test
    void equalsReturnsFalseForNull() {
        IssueId id = new IssueId("JAVA", 10);

        assertFalse(id.equals(null));
    }

    @Test
    void equalsReturnsFalseForAnotherType() {
        IssueId id = new IssueId("JAVA", 10);

        assertFalse(id.equals("JAVA"));
    }

    @Test
    void constructorRejectsNullOrEmptyProjectCode() {
        assertThrows(IllegalArgumentException.class,
                () -> new IssueId(null, 10));

        assertThrows(IllegalArgumentException.class,
                () -> new IssueId("", 10));
    }

    @Test
    void gettersReturnCorrectValues() {
        IssueId id = new IssueId("JAVA", 15);

        assertEquals("JAVA", id.getProjectCode());
        assertEquals(15, id.getNumber());
    }
}