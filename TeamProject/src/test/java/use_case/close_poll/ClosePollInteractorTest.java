package use_case.close_poll;

import junit.framework.TestCase;

import data_access.InMemoryPollDataAccessObject;
import entity.AvailabilityPoll;
import entity.PollOption;
import entity.Task;
import entity.User;
import entity.UserFactory;

import interface_adapters.presenters.ClosePollPresenter;
import interface_adapters.view_models.PollViewModel;

import java.time.LocalDateTime;

public class ClosePollInteractorTest extends TestCase {
    private InMemoryPollDataAccessObject dataAccess;
    private ClosePollInteractor interactor;

    private AvailabilityPoll poll;
    private User creator;
    private User otherUser;
    private UserFactory userFactory;
    private PollOption option1;
    private PollOption option2;

    @Override
    protected void setUp() {
        dataAccess = new InMemoryPollDataAccessObject();

        PollViewModel viewModel = new PollViewModel();
        ClosePollPresenter presenter = new ClosePollPresenter(viewModel);

        interactor = new ClosePollInteractor(dataAccess, presenter);

        userFactory = new UserFactory();

        creator = userFactory.create("creator", "password", "blue");
        otherUser = userFactory.create("otherUser", "password", "red");

        Task task = new Task(1, "group1", "Project Meeting", "Discuss progress"
        );
        poll = new AvailabilityPoll(1, "Meeting Poll", task, creator);
        option1 = new PollOption(1, LocalDateTime.now().plusDays(1));
        option2 = new PollOption(2, LocalDateTime.now().plusDays(2));

        poll.addOption(option1);
        poll.addOption(option2);

        dataAccess.save(poll);
    }

    public void testClosePollSuccessfully() {

        ClosePollInputData inputData = new ClosePollInputData(1, creator, option1);

        interactor.closePoll(inputData);

        assertTrue(poll.isClosed());
        assertEquals(option1, poll.getConfirmedOption());
        assertEquals(option1.getDateTime(), poll.getTask().getScheduledDateTime());
    }

    public void testRejectNonCreator() {

        try {
            interactor.closePoll(new ClosePollInputData(1, otherUser, option1));

            fail("Only the creator should be able to close the poll.");

        } catch (IllegalArgumentException e) {
            assertFalse(poll.isClosed());
        }
    }

    public void testRejectInvalidOption() {

        PollOption invalidOption = new PollOption(99, LocalDateTime.now().plusDays(3));

        try {
            interactor.closePoll(new ClosePollInputData(1, creator, invalidOption));
            fail("Should reject an option that does not belong to the poll.");

        } catch (IllegalArgumentException e) {
            assertFalse(poll.isClosed());
        }
    }

    public void testRejectAlreadyClosedPoll() {

        interactor.closePoll(new ClosePollInputData(1, creator, option1));

        try {
            interactor.closePoll(new ClosePollInputData(1, creator, option2));

            fail("Should not allow an already-closed poll to close again.");

        } catch (IllegalStateException e) {
            assertTrue(poll.isClosed());
            assertEquals(option1, poll.getConfirmedOption());
        }
    }
}
