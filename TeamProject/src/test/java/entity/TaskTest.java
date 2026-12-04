package entity;

import junit.framework.TestCase;

public class TaskTest extends TestCase {

    public void testNewTaskIsNotDeleted() {
        Task task = new Task(1, "g", "Get Bubble Tea", "Desc");
        assertFalse(task.isDeleted());
    }

    public void testDeleteMovesTaskToTrash() {
        Task task = new Task(1, "g", "Get Bubble Tea", "Desc");
        task.delete();
        assertTrue(task.isDeleted());
    }

    public void testRestoreTakesTaskOutOfTrash() {
        Task task = new Task(1, "g", "Get Bubble Tea", "Desc");
        task.delete();
        task.restore();
        assertFalse(task.isDeleted());
    }
}
