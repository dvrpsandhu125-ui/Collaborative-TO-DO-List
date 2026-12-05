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
        User user = userFactory.create("u1", "Veronica", "123456", "#FFF4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();

        EditColorInputData inputData = new EditColorInputData("u1", "Veronica", "123456","#FFD4E9");

        userRepository.updateColor(user);

        EditColorOutputBoundary successPresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                assertEquals("#FFD4E9", outputData.getColor());
                assertEquals("#FFD4E9", userRepository.get("u1").getColor());
            }

            @Override
            public void prepareFailView(String errorMessage) {
                fail("Use case failure is unexpected: " + errorMessage);

            }
        };
        EditColorInputBoundary interactor = new EditColorInteractor(userRepository, successPresenter, userFactory);
        interactor.execute(inputData);
    }

    @Test
    void colorEmpty() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("u1", "Veronica", "123456", "#FFF4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updateColor(user);

        EditColorInputData inputData = new EditColorInputData("u1", "Veronica", "123456","");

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

        assertEquals("#FFF4E9", userRepository.get("u1").getColor());

    }

    @Test
    void sameColor() {
        UserFactory userFactory = new UserFactory();
        User user = userFactory.create("u1", "Veronica", "123456", "#FFD4E9");

        EditColorUserDataAccessInterface userRepository = new InMemoryUserDataAccessObject();
        userRepository.updateColor(user);

        EditColorInputData inputData = new EditColorInputData("u1", "Veronica","123456","#FFD4E9");

        // This creates a presenter that tests whether the test case is as we expect.
        EditColorOutputBoundary successPresenter = new EditColorOutputBoundary() {
            @Override
            public void prepareSuccessView(EditColorOutputData outputData) {
                assertEquals("#FFD4E9", outputData.getColor());
                assertEquals("#FFD4E9", userRepository.get("u1").getColor());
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
