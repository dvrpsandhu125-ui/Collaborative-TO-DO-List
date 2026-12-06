package use_case.vote_on_poll;

import junit.framework.TestCase;
import data_access.InMemoryPollDataAccessObject;
import entity.AvailabilityPoll;
import entity.PollOption;
import entity.Task;
import entity.User;
import entity.UserFactory;
import interface_adapters.presenters.VoteOnPollPresenter;
import interface_adapters.view_models.PollViewModel;

import java.time.LocalDateTime;

public class VoteOnPollInteractorTest extends TestCase{
    private InMemoryPollDataAccessObject dataAccess;
    private VoteOnPollInteractor interactor;

    private AvailabilityPoll poll;
    private User creator;
    private User voter;
    private PollOption option1;
    private PollOption option2;

    @Override
    protected void setUp() {
        dataAccess = new InMemoryPollDataAccessObject();

        PollViewModel viewModel = new PollViewModel();
        VoteOnPollPresenter presenter = new VoteOnPollPresenter(viewModel);

        interactor = new VoteOnPollInteractor(dataAccess, presenter);

        UserFactory userFactory = new UserFactory();
        creator = userFactory.create("creator", "password", "blue");
        voter = userFactory.create("voter", "password", "red");

        Task task = new Task(1, "group1", "Project Meeting", "Discuss progress");
        poll = new AvailabilityPoll(1, "Meeting Poll", task, creator);
        option1 = new PollOption(1, LocalDateTime.now().plusDays(1));
        option2 = new PollOption(2, LocalDateTime.now().plusDays(2));

        poll.addOption(option1);
        poll.addOption(option2);

        dataAccess.save(poll);
    }

    public void testVoteSuccessfully() {
        VoteOnPollInputData inputData = new VoteOnPollInputData(1, 1, voter);

        interactor.vote(inputData);

        assertEquals(1, poll.getVoteCount(option1));
        assertNotNull(dataAccess.get(1));
        assertEquals(1, dataAccess.get(1).getVoteCount(option1));
    }

    public void testChangeVote() {
        interactor.vote(new VoteOnPollInputData(1, 1, voter));
        interactor.vote(new VoteOnPollInputData(1, 2, voter));

        assertEquals(0, poll.getVoteCount(option1));
        assertEquals(1, poll.getVoteCount(option2));
    }

    public void testRejectInvalidPollId() {
        try {
            interactor.vote(new VoteOnPollInputData(999, 1, voter));
            fail("Should reject an invalid poll ID.");
        } catch (IllegalArgumentException e) {
            assertEquals("Poll not found.", e.getMessage());
        }
    }

    public void testRejectInvalidOptionId() {
        try {
            interactor.vote(new VoteOnPollInputData(1, 999, voter));
            fail("Should reject an invalid option ID.");
        } catch (IllegalArgumentException e) {
            assertEquals("Poll Option not found.", e.getMessage());
        }
    }
}
