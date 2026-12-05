package data_access;

import entity.Task;
import junit.framework.TestCase;

public class InMemoryTrashDataAccessTest extends TestCase {

    public void testSavedTaskCanBeFetchedById() {
        InMemoryTrashDataAccess dataAccess = new InMemoryTrashDataAccess();
        Task task = new Task(7, "g", "Task Name", "Desc");
        dataAccess.saveTask(task);
        assertSame(task, dataAccess.getTask(7));
    }

    public void testMissingTaskIsNull() {
        assertNull(new InMemoryTrashDataAccess().getTask(99));
    }

    public void testGetTasksByGroupOnlyReturnsThatGroup() {
        InMemoryTrashDataAccess dataAccess = new InMemoryTrashDataAccess();
        dataAccess.saveTask(new Task(1, "a", "One", "d"));
        dataAccess.saveTask(new Task(2, "b", "Two", "d"));
        assertEquals(1, dataAccess.getTasksByGroup("a").size());
    }
}