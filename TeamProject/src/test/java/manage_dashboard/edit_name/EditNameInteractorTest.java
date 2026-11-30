/*
package manage_dashboard.edit_name;

import entity.User;
import entity.UserFactory;
import data_access.InMemoryUserDataAccessObject;
import org.junit.jupiter.api.Test;
import use_case.manage_dashboard.edit_name.*;

import static org.junit.jupiter.api.Assertions.*;

public class EditNameInteractorTest {

    @Test
    void successTest() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        //need to change to edit color user DA.
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        EditNameInputData inputData = new EditNameInputData("Veronica", "VeronicaK");

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary successPresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // want to test whether the username changed, and if the old username returns null (?)
                assertEquals("VeronicaK", outputData.getUsername());
                assertSame(user, userRepository.get("VeronicaK"));
                assertEquals("VeronicaK", userRepository.get("VeronicaK").getName());
                assertNull(userRepository.get("Veronica"));
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, successPresenter);
        interactor.execute(inputData);
    }

    @Test
    void userNotFound() {
        EditNameInputData inputData = new EditNameInputData("Veronica","VeronicaK");
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary failurePresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Veronica: Account does not exist.", error);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void nameEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");


        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(user);

        EditNameInputData inputData = new EditNameInputData("Veronica", "");

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary failurePresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("No username was ever selected.", error);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);

        assertEquals(user, userRepository.get("Veronica"));

    }

    @Test
    void sameName() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFD4E9");

        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(user);

        EditNameInputData inputData = new EditNameInputData("Veronica", "Veronica");

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary successPresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                assertEquals("Veronica", outputData.getUsername());
                assertEquals(user, userRepository.get("Veronica"));
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected: " + error);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, successPresenter);
        interactor.execute(inputData);

    }

    @Test
    void usernameTaken() {
        UserFactory userFactory = new UserFactory();
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        // First user
        User user1 = userFactory.create("Veronica", "123456", "#FFD4E9");

        userRepository.save(user1);

        // Second user
        User user2 = userFactory.create("VeronicaK", "654321", "#FFD4E8");

        userRepository.save(user2);

        // Input data
        EditNameInputData inputData = new EditNameInputData("Veronica", "VeronicaK");

        EditNameOutputBoundary failurePresenter = new EditNameOutputBoundary() {

            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String errorMessage) {
                assertEquals("VeronicaK: Username is already taken.", errorMessage);
            }
        };
        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);

        // compare fields, not objects since changing fields preserves the object.
        assertEquals("Veronica", userRepository.get("Veronica").getName());
        assertEquals("VeronicaK", userRepository.get("VeronicaK").getName());
        assertEquals("654321", userRepository.get("VeronicaK").getPassword());
    }
}
 */