package use_case.create_edit_group.edit_group_name;

import entity.Group;
import use_case.create_edit_group.GroupDataAccessInterface;

public class EditGroupNameInteractor implements EditGroupNameInputBoundary {
    private final GroupDataAccessInterface groupDataAccess;
    private final EditGroupNameOutputBoundary presenter;

    public EditGroupNameInteractor(GroupDataAccessInterface groupDataAccess,
                                   EditGroupNameOutputBoundary presenter) {
        this.groupDataAccess = groupDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(EditGroupNameInputData inputData) {
        final Group group = groupDataAccess.get(inputData.getGroupId());
        final String name = inputData.getNewName() == null ? "" : inputData.getNewName().trim();

        if (group == null) {
            presenter.prepareFailView("Group not found.");
        } else if (!group.isMember(inputData.getRequesterUsername())) {
            presenter.prepareFailView("Only group members can edit the group name.");
        } else if (name.isEmpty()) {
            presenter.prepareFailView("Group name cannot be empty.");
        } else if (name.length() > Group.MAX_NAME_LENGTH) {
            presenter.prepareFailView("Group name cannot exceed " + Group.MAX_NAME_LENGTH + " characters.");
        } else {
            group.setName(name);
            try {
                groupDataAccess.save(group);
            } catch (RuntimeException e) {
                presenter.prepareFailView("The name could not be saved. Please try again.");
                return;
            }
            presenter.prepareSuccessView(new EditGroupNameOutputData(group.getId(), name));
        }
    }
}
