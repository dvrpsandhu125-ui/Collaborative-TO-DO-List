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
        EditNameUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        EditNameInputData inputData = new EditNameInputData("Veronica", "VeronicaK", "123456", "#FFF4E9");

        userRepository.updateUsername("Veronica", user);

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary successPresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // want to test whether the username changed, and if the old username returns null (?)
                assertEquals("VeronicaK", outputData.getUsername());
                assertEquals("123456", userRepository.get("VeronicaK").getPassword());
                assertEquals("#FFF4E9", userRepository.get("VeronicaK").getColor());
                assertEquals("VeronicaK", userRepository.get("VeronicaK").getName());
                assertNull(userRepository.get("Veronica"));
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);
    }

    @Test
    void sameName() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        //need to change to edit color user DA.
        EditNameUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        EditNameInputData inputData = new EditNameInputData("Veronica", "Veronica", "123456", "#FFF4E9");

        userRepository.updateUsername("Veronica", user);

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary successPresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // want to test whether the username changed, and if the old username returns null (?)
                assertEquals("Veronica", outputData.getUsername());
                assertEquals("123456", userRepository.get("Veronica").getPassword());
                assertEquals("#FFF4E9", userRepository.get("Veronica").getColor());
                assertEquals("Veronica", userRepository.get("Veronica").getName());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);
    }

    @Test
    void nameEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");


        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(user);

        EditNameInputData inputData = new EditNameInputData("Veronica", "", "123456", "#FFF4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditNameOutputBoundary failurePresenter = new EditNameOutputBoundary() {
            @Override
            public void prepareSuccessView(EditNameOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("New name is empty.", error);
            }
        };

        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, failurePresenter, userFactory);
        interactor.execute(inputData);

        //assertEquals(user, userRepository.get("Veronica"));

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
        EditNameInputData inputData = new EditNameInputData("Veronica", "VeronicaK", "123456", "#FFF4E9");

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
        EditNameInputBoundary interactor = new EditNameInteractor(userRepository, failurePresenter, userFactory);
        interactor.execute(inputData);

        // compare fields, not objects since changing fields preserves the object.
        assertEquals("Veronica", userRepository.get("Veronica").getName());
        assertEquals("VeronicaK", userRepository.get("VeronicaK").getName());
        assertEquals("654321", userRepository.get("VeronicaK").getPassword());
    }
}
