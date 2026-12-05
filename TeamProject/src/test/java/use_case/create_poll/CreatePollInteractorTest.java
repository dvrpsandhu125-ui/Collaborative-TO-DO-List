package use_case.create_poll;

import data_access.InMemoryPollDataAccessObject;
import entity.Task;
import entity.User;
import entity.UserFactory;
import junit.framework.TestCase;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;


public class CreatePollInteractorTest extends TestCase{
    private InMemoryPollDataAccessObject dataAccess;
    private TestPresenter presenter;
    private CreatePollInteractor interactor;

    private Task task;
    private User creator;

    @Override
    protected void setUp() {
        dataAccess = new InMemoryPollDataAccessObject();
        presenter = new TestPresenter();

        interactor = new CreatePollInteractor(dataAccess, presenter);

        task = new Task(1, "group1", "Project Meeting", "Discuss project progress");

        UserFactory userFactory = new UserFactory();
        creator = userFactory.create("testUser", "password", "blue");
    }

    public void testCreatePollSuccessfully() {

        CreatePollInputData inputData = new CreatePollInputData("Meeting Poll", task, creator,
                Arrays.asList(LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2)));

        interactor.createPoll(inputData);

        assertNotNull(dataAccess.get(1));
        assertEquals("Meeting Poll", dataAccess.get(1).getTitle());
        assertNotNull(presenter.outputData);
    }

    // Test 2: Reject past dates
    public void testRejectPastDate() {

        CreatePollInputData inputData = new CreatePollInputData( "Meeting Poll", task, creator,
                Arrays.asList(LocalDateTime.now().minusDays(1), LocalDateTime.now().plusDays(2)));

        interactor.createPoll(inputData);

        assertEquals(
                "Date and time must be in the future.",
                presenter.errorMessage
        );

        assertNull(dataAccess.get(1));
    }

    public void testRejectInsufficientOptions() {

        CreatePollInputData inputData = new CreatePollInputData( "Meeting Poll", task, creator,
                Collections.singletonList(LocalDateTime.now().plusDays(1)));

        interactor.createPoll(inputData);

        assertEquals(
                "A poll must have at least two options.",
                presenter.errorMessage
        );

        assertNull(dataAccess.get(1));
    }

    public void testDefaultPollTitle() {
        CreatePollInputData inputData = new CreatePollInputData(
                "", task, creator,
                Arrays.asList(
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(2)
                )
        );

        interactor.createPoll(inputData);

        assertEquals("Poll #1", dataAccess.get(1).getTitle());
    }

    private static class TestPresenter implements CreatePollOutputBoundary {

        private CreatePollOutputData outputData;
        private String errorMessage;

        @Override
        public void prepareSuccessView(CreatePollOutputData outputData) {
            this.outputData = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            this.errorMessage = errorMessage;
        }
    }
}

