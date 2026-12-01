package create_edit_group.create_group;


import data_access.InMemoryGroupDataAccessObject;
import entity.Group;
import org.junit.jupiter.api.Test;
import use_case.create_edit_group.create_group.CreateGroupInputData;
import use_case.create_edit_group.create_group.CreateGroupInteractor;
import use_case.create_edit_group.create_group.CreateGroupOutputBoundary;
import use_case.create_edit_group.create_group.CreateGroupOutputData;

import static org.junit.jupiter.api.Assertions.*;

public class CreateGroupInteractorTest {

    private static class CountingDAO extends InMemoryGroupDataAccessObject {
        int saveCount = 0;

        @Override
        public void save(Group group) {
            saveCount++;
            super.save(group);
        }
    }

    private static class RecordingPresenter implements CreateGroupOutputBoundary {
        CreateGroupOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(CreateGroupOutputData outputData) { success = outputData; }

        @Override
        public void prepareFailView(String errorMessage) { failure = errorMessage; }
    }

    @Test
    void successTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)

                .execute(new CreateGroupInputData("alice", "Study Group"));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        assertEquals("Study Group", presenter.success.getGroupName());

        Group saved = repo.get(presenter.success.getGroupId());
        assertNotNull(saved);
        assertEquals("alice", saved.getAdminUsername());
        assertTrue(saved.isMember("alice"));
        assertEquals(1, repo.saveCount);
    }

    @Test
    void nameIsTrimmedTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)
                .execute(new CreateGroupInputData("alice", "  Study Group  "));

        assertEquals("Study Group", presenter.success.getGroupName());
    }

    @Test
    void nameAtLimitSucceedsTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)
                .execute(new CreateGroupInputData("alice", "a".repeat(Group.MAX_NAME_LENGTH)));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
    }

    @Test
    void emptyNameFailsTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)
                .execute(new CreateGroupInputData("alice", "   "));

        assertNull(presenter.success);
        assertEquals("Group name cannot be empty.", presenter.failure);
        assertEquals(0, repo.saveCount);
    }

    @Test
    void nullNameFailsTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)
                .execute(new CreateGroupInputData("alice", null));

        assertEquals("Group name cannot be empty.", presenter.failure);
        assertEquals(0, repo.saveCount);
    }

    @Test
    void nameTooLongFailsTest() {
        CountingDAO repo = new CountingDAO();
        RecordingPresenter presenter = new RecordingPresenter();

        new CreateGroupInteractor(repo, presenter)
                .execute(new CreateGroupInputData("alice", "a".repeat(Group.MAX_NAME_LENGTH + 1)));

        assertNull(presenter.success);
        assertEquals("Group name cannot exceed " + Group.MAX_NAME_LENGTH + " characters.", presenter.failure);
        assertEquals(0, repo.saveCount);
    }
}
