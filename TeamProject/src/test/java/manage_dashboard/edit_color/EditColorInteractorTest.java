package manage_dashboard.edit_color;

import entity.User;
import entity.UserFactory;
import data_access.InMemoryUserDataAccessObject;
import org.junit.jupiter.api.Test;
import use_case.manage_dashboard.edit_color.*;

import static org.junit.jupiter.api.Assertions.*;

class EditColorInteractorTest {

    @Test
    void successTest() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        EditColorInputData inputData = new EditColorInputData("Veronica","123456", "#FFD4E9");

        userRepository.updateColor(user);

        EditColorOutputBoundary successPresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                assertEquals("#FFD4E9", outputData.getColor());
                assertEquals("#FFD4E9", userRepository.get("Veronica").getColor());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);

            }
        };
        EditColorInputBoundary interactor = new EditColorInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);
    }

    /* I'm going to ask the TA if I need this test.
    @Test
    void userNotFound() {
        UserFactory userFactory = new UserFactory();

        EditColorInputData inputData = new EditColorInputData("Veronica", "123456", "#FFD4E9");
        InMemoryUserDataAccessObject userRepository = new InMemoryUserDataAccessObject();

        // This creates a presenter that tests whether the test case is as we expect.
        EditColorOutputBoundary failurePresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String errorMessage) {
                assertEquals("Veronica: Account does not exist.", errorMessage);
            }
        };

        EditColorInputBoundary interactor = new EditColorInteractor(userRepository, failurePresenter, userFactory);
        interactor.execute(inputData);
        }
     */
    @Test
    void colorEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFF4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updateColor(user);

        EditColorInputData inputData = new EditColorInputData("Veronica", "123456", "");

        // This creates a presenter that tests whether the test case is as we expect.
        EditColorOutputBoundary failurePresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                // should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(String errorMessage) {
                assertEquals("No color was ever selected.", errorMessage);
            }
        };

        EditColorInputBoundary interactor = new EditColorInteractor(userRepository, failurePresenter, userFactory);
        interactor.execute(inputData);

        assertEquals("#FFF4E9", userRepository.get("Veronica").getColor());

    }

    @Test
    void sameColor() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("Veronica", "123456", "#FFD4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updateColor(user);

        EditColorInputData inputData = new EditColorInputData("Veronica","123456","#FFD4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditColorOutputBoundary successPresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                assertEquals("#FFD4E9", outputData.getColor());
                assertEquals("#FFD4E9", userRepository.get("Veronica").getColor());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);
            }
        };

        EditColorInputBoundary interactor = new EditColorInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);

    }

}
