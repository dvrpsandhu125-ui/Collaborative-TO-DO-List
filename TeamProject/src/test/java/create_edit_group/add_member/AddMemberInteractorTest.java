package create_edit_group.add_member;

import data_access.InMemoryGroupDataAccessObject;
import data_access.UserLookupInterface;
import entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import use_case.create_edit_group.add_member.AddMemberInputData;
import use_case.create_edit_group.add_member.AddMemberInteractor;
import use_case.create_edit_group.add_member.AddMemberOutputBoundary;
import use_case.create_edit_group.add_member.AddMemberOutputData;

import static org.junit.jupiter.api.Assertions.*;

public class AddMemberInteractorTest {

    private static class RecordingPresenter implements AddMemberOutputBoundary {
        AddMemberOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(AddMemberOutputData outputData) { success = outputData; }

        @Override
        public void prepareFailView(String errorMessage) { failure = errorMessage; }
    }

    private InMemoryGroupDataAccessObject repo;
    private RecordingPresenter presenter;
    private AddMemberInteractor interactor;
    private Group group;

    @BeforeEach
    void setUp() {
        repo = new InMemoryGroupDataAccessObject();
        group = new Group("Study Group", "alice");
        repo.save(group);

        UserLookupInterface users = username ->
                username.equals("alice") || username.equals("bob") || username.equals("carol");

        presenter = new RecordingPresenter();
        interactor = new AddMemberInteractor(repo, users, presenter);
    }

    @Test
    void successTest() {
        interactor.execute(new AddMemberInputData("alice", group.getId(), "bob"));

        assertNull(presenter.failure);
        assertNotNull(presenter.success);
        assertEquals("bob", presenter.success.getAddedUsername());
        assertEquals(group.getId(), presenter.success.getGroupId());
        assertTrue(repo.get(group.getId()).isMember("bob"));
    }

    @Test
    void usernameIsTrimmedTest() {
        interactor.execute(new AddMemberInputData("alice", group.getId(), "  bob "));

        assertNull(presenter.failure);
        assertTrue(repo.get(group.getId()).isMember("bob"));
    }

    @Test
    void groupNotFoundTest() {
        interactor.execute(new AddMemberInputData("alice", "no-such-id", "bob"));

        assertNull(presenter.success);
        assertEquals("Group not found.", presenter.failure);
    }

    @Test
    void requesterNotMemberTest() {
        interactor.execute(new AddMemberInputData("carol", group.getId(), "bob"));

        assertNull(presenter.success);
        assertEquals("Only group members can add other users.", presenter.failure);
        assertFalse(repo.get(group.getId()).isMember("bob"));
    }

    @Test
    void usernameDoesNotExistTest() {
        interactor.execute(new AddMemberInputData("alice", group.getId(), "ghost"));

        assertNull(presenter.success);
        assertEquals("User \"ghost\" does not exist. Please try again.", presenter.failure);
        assertFalse(repo.get(group.getId()).isMember("ghost"));
    }

    @Test
    void alreadyMemberTest() {
        interactor.execute(new AddMemberInputData("alice", group.getId(), "bob"));
        presenter.success = null;

        interactor.execute(new AddMemberInputData("alice", group.getId(), "bob"));

        assertNull(presenter.success);
        assertEquals("\"bob\" is already in this group.", presenter.failure);
    }

    @Test
    void addingYourselfFailsTest() {
        interactor.execute(new AddMemberInputData("alice", group.getId(), "alice"));

        assertNull(presenter.success);
        assertEquals("\"alice\" is already in this group.", presenter.failure);
    }
}
