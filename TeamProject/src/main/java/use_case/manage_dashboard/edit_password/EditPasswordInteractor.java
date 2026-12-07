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
    public void execute(EditPasswordInputData editPasswordInputData) {

        // 1st case: No password was typed.
        if ("".equals(editPasswordInputData.getPassword())) {
            userPresenter.prepareFailView("No password was ever chosen.");
        }
        else {
            final User existing = userDataAccessObject.get(editPasswordInputData.getUserId());
            final User updated = userFactory.create(
                    existing.getUserId(),
                    existing.getName(),
                    editPasswordInputData.getPassword(),
                    existing.getColor());

            userDataAccessObject.updatePassword(updated);

            final EditPasswordOutputData editPasswordOutputData = new EditPasswordOutputData(updated.getPassword());
            userPresenter.prepareSuccessView(editPasswordOutputData);

        }
    }
}
