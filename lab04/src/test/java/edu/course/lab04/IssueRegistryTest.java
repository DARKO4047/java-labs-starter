package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;

class IssueRegistryTest {

    @Test
    void addAndGetTaskByDifferentEqualKey() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        ProjectTask task = new ProjectTask(TaskStatus.IN_WORK, 50);

        registry.addOrReplaceTask(firstId, task);

        assertSame(task, registry.getTask(secondId));
    }

    @Test
    void addingTaskWithEqualKeyReplacesOldValue() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("JAVA", 10);
        IssueId secondId = new IssueId("JAVA", 10);

        ProjectTask firstTask = new ProjectTask(TaskStatus.TO_DO, 20);
        ProjectTask secondTask = new ProjectTask(TaskStatus.IN_WORK, 70);

        registry.addOrReplaceTask(firstId, firstTask);
        registry.addOrReplaceTask(secondId, secondTask);

        assertSame(secondTask, registry.getTask(firstId));
        assertEquals(1, registry.getSize());
    }

    @Test
    void differentKeysWithSameHashCodeStoreDifferentValues() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("Aa", 10);
        IssueId secondId = new IssueId("BB", 10);

        ProjectTask firstTask = new ProjectTask(TaskStatus.TO_DO, 20);
        ProjectTask secondTask = new ProjectTask(TaskStatus.DONE, 80);

        assertEquals(firstId.hashCode(), secondId.hashCode());
        assertNotEquals(firstId, secondId);

        registry.addOrReplaceTask(firstId, firstTask);
        registry.addOrReplaceTask(secondId, secondTask);

        assertSame(firstTask, registry.getTask(firstId));
        assertSame(secondTask, registry.getTask(secondId));
        assertEquals(2, registry.getSize());
    }

    @Test
    void containsTaskReturnsTrueForExistingKey() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask(TaskStatus.TO_DO, 20);

        registry.addOrReplaceTask(id, task);

        assertTrue(registry.containsTask(id));
    }

    @Test
    void containsTaskReturnsFalseForMissingKey() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 10);

        assertFalse(registry.containsTask(id));
    }

    @Test
    void removeTaskDeletesValueAndDecreasesSize() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 10);
        ProjectTask task = new ProjectTask(TaskStatus.IN_WORK, 50);

        registry.addOrReplaceTask(id, task);

        ProjectTask removedTask = registry.removeTask(id);

        assertSame(task, removedTask);
        assertFalse(registry.containsTask(id));
        assertNull(registry.getTask(id));
        assertEquals(0, registry.getSize());
    }

    @Test
    void removeTaskReturnsNullForMissingKey() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("JAVA", 10);

        assertNull(registry.removeTask(id));
        assertEquals(0, registry.getSize());
    }

    @Test
    void getSizeReturnsCorrectNumberOfElements() {
        IssueRegistry registry = new IssueRegistry();

        registry.addOrReplaceTask(
                new IssueId("JAVA", 1),
                new ProjectTask(TaskStatus.TO_DO, 10));

        registry.addOrReplaceTask(
                new IssueId("JAVA", 2),
                new ProjectTask(TaskStatus.IN_WORK, 20));

        assertEquals(2, registry.getSize());
    }

    @Test
    void mutableKeyCanBecomeUnreachableAfterMutation() {
        HashMap<Date, String> map = new HashMap<>();

        Date key = new Date(1L);

        map.put(key, "Значение");

        int originalHashCode = key.hashCode();

        key.setTime(2L);

        assertNotEquals(originalHashCode, key.hashCode());

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));

        assertEquals(1, map.size());
    }
}