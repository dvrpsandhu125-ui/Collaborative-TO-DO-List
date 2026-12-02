package use_case.trash;

import data_access.InMemoryTrashDataAccess;
import entity.Task;
import junit.framework.TestCase;

public class TrashInteractorTest extends TestCase {
    private static final String GROUP = "g";

    private InMemoryTrashDataAccess dataAccess;
    private RecordingPresenter presenter;
    private TrashInteractor interactor;

    @Override
    protected void setUp() {
        dataAccess = new InMemoryTrashDataAccess();
        dataAccess.saveTask(new Task(1, GROUP, "Buy snacks", "d"));
        presenter = new RecordingPresenter();
        interactor = new TrashInteractor(dataAccess, presenter);
    }

    public void testMoveToTrashPutsTaskInTrashList() {
        interactor.moveToTrash(new TrashInputData(1, GROUP));
        assertTrue(dataAccess.getTask(1).isDeleted());
        assertEquals(0, presenter.last.getActiveTasks().size());
        assertEquals(1, presenter.last.getTrashedTasks().size());
    }

    public void testRestoreBringsTaskBackToActiveList() {
        interactor.moveToTrash(new TrashInputData(1, GROUP));
        interactor.restore(new TrashInputData(1, GROUP));
        assertFalse(dataAccess.getTask(1).isDeleted());
        assertEquals(1, presenter.last.getActiveTasks().size());
        assertEquals(0, presenter.last.getTrashedTasks().size());
    }

    public void testMissingTaskReportsFailure() {
        interactor.moveToTrash(new TrashInputData(99, GROUP));
        assertEquals("Task not found.", presenter.failMessage);
        assertNull(presenter.last);
    }

    public void testShowTrashListsActiveAndTrashedTasks() {
        dataAccess.saveTask(new Task(2, GROUP, "Book room", "d"));
        interactor.moveToTrash(new TrashInputData(2, GROUP));
        interactor.showTrash(GROUP);
        assertEquals(1, presenter.last.getActiveTasks().size());
        assertEquals(1, presenter.last.getTrashedTasks().size());
    }

    /** A fake presenter that just remembers what it was given. */
    private static class RecordingPresenter implements TrashOutputBoundary {
        TrashOutputData last;
        String failMessage;

        @Override
        public void presentTrash(TrashOutputData outputData) {
            last = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            failMessage = errorMessage;
        }
    }
}