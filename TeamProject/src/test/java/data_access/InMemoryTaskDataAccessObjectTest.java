package data_access;

import entity.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for InMemoryTaskDataAccessObject, the task storage shared by Tasks, Trash and Attachments.
 */
public class InMemoryTaskDataAccessObjectTest {
    private InMemoryTaskDataAccessObject storage;

    @BeforeEach
    public void setUp() {
        storage = new InMemoryTaskDataAccessObject();
    }

    @Test
    public void savedTaskCanBeFound() {
        Task task = new Task(1, "g1", "Buy plates", "d");
        storage.saveTask(task);
        assertSame(task, storage.getTask(1));
    }

    @Test
    public void missingTaskIsNull() {
        assertNull(storage.getTask(99));
    }

    @Test
    public void savingSameIdReplaces() {
        storage.saveTask(new Task(1, "g1", "Old name", "d"));
        Task updated = new Task(1, "g1", "New name", "d");
        storage.saveTask(updated);
        assertSame(updated, storage.getTask(1));
    }

    @Test
    public void generatedIdsAreDifferent() {
        int first = storage.generateTaskId();
        int second = storage.generateTaskId();
        assertTrue(first != second);
        assertTrue(second > first);
    }

    @Test
    public void tasksByGroupOnlyThatGroup() {
        storage.saveTask(new Task(1, "g1", "One", "d"));
        storage.saveTask(new Task(2, "g2", "Two", "d"));
        storage.saveTask(new Task(3, "g1", "Three", "d"));
        List<Task> result = storage.getTasksByGroup("g1");
        assertEquals(2, result.size());
    }

    @Test
    public void tasksByGroupIncludesTrashed() {
        Task task = new Task(1, "g1", "One", "d");
        task.delete();
        storage.saveTask(task);
        assertEquals(1, storage.getTasksByGroup("g1").size());
    }

    @Test
    public void emptyGroupGivesEmptyList() {
        assertTrue(storage.getTasksByGroup("nobody").isEmpty());
    }

    @Test
    public void groupIdOfTaskIsFound() {
        storage.saveTask(new Task(4, "g7", "Slides", "d"));
        assertEquals("g7", storage.getGroupIdOfTask(4));
    }

    @Test
    public void groupIdOfMissingTaskIsNull() {
        assertNull(storage.getGroupIdOfTask(42));
    }
}