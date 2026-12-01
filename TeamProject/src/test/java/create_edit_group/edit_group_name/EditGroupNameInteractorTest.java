package create_edit_group.edit_group_name;

import data_access.InMemoryGroupDataAccessObject;
import entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import use_case.create_edit_group.edit_group_name.EditGroupNameInputData;
import use_case.create_edit_group.edit_group_name.EditGroupNameInteractor;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputBoundary;
import use_case.create_edit_group.edit_group_name.EditGroupNameOutputData;

import static org.junit.jupiter.api.Assertions.*;

public class EditGroupNameInteractorTest {

    private static class RecordingPresenter implements EditGroupNameOutputBoundary {
        EditGroupNameOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(EditGroupNameOutputData outputData) { success = outputData; }

        @Override
        public void prepareFailView(String errorMessage) { failure = errorMessage; }
    }

    private InMemoryGroupDataAccessObject repo;
    private RecordingPresenter presenter;
    private EditGroupNameInteractor interactor;
    private Group group;

    @BeforeEach
    void setUp() {
        repo = new InMemoryGroupDataAccessObject();
        group = new Group("Study Group", "alice");
        group.addMember("bob");
        repo.save(group);

        presenter = new RecordingPresenter();
        interactor = new EditGroupNameInteractor(repo, presenter);
    }

    @Test
    void successTest() {
        interactor.execute(new EditGroupNameInputData("alice", group.getId(), "Project Team"));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        assertEquals("Project Team", presenter.success.getNewName());
        assertEquals("Project Team", repo.get(group.getId()).getName());
    }

    @Test
    void nonAdminMemberCanRenameTest() {
        interactor.execute(new EditGroupNameInputData("bob", group.getId(), "Bob's Team"));

        assertNull(presenter.failure);
        assertEquals("Bob's Team", repo.get(group.getId()).getName());
    }

    @Test
    void newNameIsTrimmedTest() {
        interactor.execute(new EditGroupNameInputData("alice", group.getId(), "  Project Team "));

        assertEquals("Project Team", repo.get(group.getId()).getName());
    }

    @Test
    void groupNotFoundTest() {
        interactor.execute(new EditGroupNameInputData("alice", "no-such-id", "New"));

        assertNull(presenter.success);
        assertEquals("Group not found.", presenter.failure);
    }

    @Test
    void requesterNotMemberTest() {
        interactor.execute(new EditGroupNameInputData("carol", group.getId(), "Hijacked"));

        assertNull(presenter.success);
        assertEquals("Only group members can edit the group name.", presenter.failure);
        assertEquals("Study Group", repo.get(group.getId()).getName());
    }

    @Test
    void emptyNameFailsTest() {
        interactor.execute(new EditGroupNameInputData("alice", group.getId(), "  "));

        assertNull(presenter.success);
        assertEquals("Group name cannot be empty.", presenter.failure);
        assertEquals("Study Group", repo.get(group.getId()).getName());
    }

    @Test
    void nameTooLongFailsTest() {
        interactor.execute(new EditGroupNameInputData(
                "alice", group.getId(), "a".repeat(Group.MAX_NAME_LENGTH + 1)));

        assertNull(presenter.success);
        assertEquals("Group name cannot exceed " + Group.MAX_NAME_LENGTH + " characters.", presenter.failure);
        assertEquals("Study Group", repo.get(group.getId()).getName());
    }
}