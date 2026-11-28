package manage_dashboard.edit_password;

import entity.User;
import entity.UserFactory;
import data_access.InMemoryUserDataAccessObject;
import org.junit.jupiter.api.Test;
import use_case.manage_dashboard.edit_password.EditPasswordInputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordInputData;
import use_case.manage_dashboard.edit_password.*;

import static org.junit.jupiter.api.Assertions.*;

class EditPasswordInteractorTest {

    @Test
    void successTest() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica","121212");

        userRepository.save(user);

        EditPasswordOutputBoundary successPresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                assertEquals("121212", outputData.getPassword());
                assertEquals("121212", userRepository.get("Veronica").getPassword());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure: Did not save or update password.");

            }
        };
        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, successPresenter);
        interactor.execute(inputData);

    }

    @Test
    void userNotFound() {
        EditPasswordInputData inputData = new EditPasswordInputData("Veronica","123456");
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        // This creates a presenter that tests whether the test case is as we expect.
        EditPasswordOutputBoundary failurePresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("Veronica: Account does not exist.", error);
            }
        };

        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void passwordEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(user);

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica", "");

        // This creates a presenter that tests whether the test case is as we expect.
        EditPasswordOutputBoundary failurePresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("No password was ever chosen: ", error);
            }
        };

        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, failurePresenter);
        interactor.execute(inputData);

        assertEquals("123456", userRepository.get("Veronica").getPassword());

    }

    @Test
    void samePassword() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFD4E9");

        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();
        userRepository.save(user);

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica", "#FFD4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditPasswordOutputBoundary successPresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                assertEquals("#FFD4E9", outputData.getPassword());
                assertEquals("#FFD4E9", userRepository.get("Veronica").getPassword());
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected: " + error);
            }
        };

        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, successPresenter);
        interactor.execute(inputData);

    }
}
