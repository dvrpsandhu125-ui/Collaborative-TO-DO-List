package use_case.manage_dashboard.edit_password;

import entity.User;
import entity.UserFactory;
import use_case.manage_dashboard.edit_password.EditPasswordInputData;
import use_case.manage_dashboard.edit_password.EditPasswordOutputBoundary;
import use_case.manage_dashboard.edit_password.EditPasswordOutputData;
import use_case.manage_dashboard.edit_password.EditPasswordUserDataAccessInterface;

public class EditPasswordInteractor implements EditPasswordInputBoundary{
    private final EditPasswordUserDataAccessInterface userDataAccessObject;
    private final EditPasswordOutputBoundary userPresenter;
    private final UserFactory userFactory;

    public EditPasswordInteractor(EditPasswordUserDataAccessInterface editPasswordUserDataAccessInterface,
                               EditPasswordOutputBoundary userPresenter,
                               UserFactory userFactory) {
        this.userDataAccessObject = editPasswordUserDataAccessInterface;
        this.userPresenter = userPresenter;
        this.userFactory = userFactory;
    }

    @Override
    public void execute(EditPasswordInputData EditPasswordInputData) {

        // 1st case: No password was typed.
        if ("".equals(EditPasswordInputData.getPassword())) {
            userPresenter.prepareFailView("No password was ever chosen.");
        }
        else {
            User user = userFactory.create(
                    EditPasswordInputData.getUserId(),
                    EditPasswordInputData.getUsername(),
                    EditPasswordInputData.getPassword(),
                    EditPasswordInputData.getColor());

            userDataAccessObject.updatePassword(user);

            final EditPasswordOutputData editPasswordOutputData = new EditPasswordOutputData(user.getPassword());
            userPresenter.prepareSuccessView(editPasswordOutputData);

        }
    }
}
