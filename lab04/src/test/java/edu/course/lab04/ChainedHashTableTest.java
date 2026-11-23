package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChainedHashTableTest {

    @Test
    void putAndGetReturnCorrectValue() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId id = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask(TaskStatus.IN_WORK, 50);

        table.put(id, task);

        assertSame(task, table.get(id));
        assertEquals(1, table.getSize());
    }

    @Test
    void getFindsValueByAnotherEqualKey() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        ProjectTask task = new ProjectTask(TaskStatus.DONE, 80);

        table.put(firstId, task);

        assertSame(task, table.get(secondId));
    }

    @Test
    void putReplacesValueForExistingKey() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        ProjectTask firstTask = new ProjectTask(TaskStatus.TO_DO, 20);
        ProjectTask secondTask = new ProjectTask(TaskStatus.DONE, 80);

        table.put(firstId, firstTask);
        table.put(secondId, secondTask);

        assertSame(secondTask, table.get(firstId));
        assertEquals(1, table.getSize());
    }

    @Test
    void differentKeysWithSameHashCodeStoreDifferentValues() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId firstId = new IssueId("Aa", 10);
        IssueId secondId = new IssueId("BB", 10);

        ProjectTask firstTask = new ProjectTask(TaskStatus.TO_DO, 20);
        ProjectTask secondTask = new ProjectTask(TaskStatus.DONE, 80);

        assertEquals(firstId.hashCode(), secondId.hashCode());
        assertNotEquals(firstId, secondId);

        table.put(firstId, firstTask);
        table.put(secondId, secondTask);

        assertSame(firstTask, table.get(firstId));
        assertSame(secondTask, table.get(secondId));
        assertEquals(2, table.getSize());
    }

    @Test
    void containsKeyReturnsCorrectResult() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId id = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask(TaskStatus.IN_WORK, 50);

        table.put(id, task);

        assertTrue(table.containsKey(id));
        assertFalse(table.containsKey(new IssueId("JAVA", 20)));
    }

    @Test
    void removeDeletesElementFromCollisionChain() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId firstId = new IssueId("Aa", 10);
        IssueId secondId = new IssueId("BB", 10);

        ProjectTask firstTask = new ProjectTask(TaskStatus.TO_DO, 20);
        ProjectTask secondTask = new ProjectTask(TaskStatus.DONE, 80);

        table.put(firstId, firstTask);
        table.put(secondId, secondTask);

        assertSame(firstTask, table.remove(firstId));

        assertNull(table.get(firstId));
        assertSame(secondTask, table.get(secondId));
        assertEquals(1, table.getSize());

        assertSame(secondTask, table.remove(secondId));

        assertEquals(0, table.getSize());
    }

    @Test
    void removeReturnsNullForMissingKey() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId id = new IssueId("JAVA", 10);

        assertNull(table.remove(id));
        assertEquals(0, table.getSize());
    }

    @Test
    void getReturnsNullForMissingKey() {
        ChainedHashTable table = new ChainedHashTable();

        IssueId id = new IssueId("JAVA", 10);

        assertNull(table.get(id));
    }
}