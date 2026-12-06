
package use_case.manage_dashboard.edit_password;

import data_access.InMemoryUserDataAccessObject;
import entity.User;
import entity.UserFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class EditPasswordInteractorTest {

    @Test
    void successTest() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        EditPasswordUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica","121212", "#FFF4E9");

        userRepository.updatePassword(user);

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
        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);

    }

    @Test
    void passwordEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        EditPasswordUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updatePassword(user);

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica", "", "#FFF4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditPasswordOutputBoundary failurePresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String error) {
                assertEquals("No password was ever chosen.", error);
            }
        };

        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, failurePresenter, userFactory);
        interactor.execute(inputData);

        assertEquals("123456", userRepository.get("Veronica").getPassword());

    }

    @Test
    void samePassword() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFD4E9");

        EditPasswordUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updatePassword(user);

        EditPasswordInputData inputData = new EditPasswordInputData("Veronica", "123456", "#FFD4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditPasswordOutputBoundary successPresenter = new EditPasswordOutputBoundary() {
            @Override
            public void prepareSuccessView(EditPasswordOutputData outputData) {
                assertEquals("123456", outputData.getPassword());
                assertEquals("123456", userRepository.get("Veronica").getPassword());
            }

            @Override
            public void prepareFailView(String error) {
                fail("Use case failure is unexpected: " + error);
            }
        };

        EditPasswordInputBoundary interactor = new EditPasswordInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);

    }
}
