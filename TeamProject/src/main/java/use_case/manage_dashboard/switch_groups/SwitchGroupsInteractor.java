package use_case.manage_dashboard.switch_groups;

import entity.Group;
import use_case.manage_dashboard.switch_groups.SwitchGroupsOutputBoundary;
import use_case.manage_dashboard.switch_groups.SwitchGroupsUserDataAccessInterface;

public class SwitchGroupsInteractor implements SwitchGroupsInputBoundary{

    private final SwitchGroupsUserDataAccessInterface groupDataAccessObject;
    private final SwitchGroupsOutputBoundary groupPresenter;

    public SwitchGroupsInteractor(SwitchGroupsUserDataAccessInterface groupDataAccessObject, SwitchGroupsOutputBoundary groupPresenter) {
        this.groupDataAccessObject = groupDataAccessObject;
        this.groupPresenter = groupPresenter;
    }

    @Override
    public void execute(SwitchGroupsInputData switchGroupsInputData) {
        // simply return the group that is selected


        Group groupSelected = groupDataAccessObject.getGroup(switchGroupsInputData.getGroupId());

        final SwitchGroupsOutputData switchGroupsOutputData = new SwitchGroupsOutputData(groupSelected.getId(), groupSelected.getName());
        groupPresenter.prepareSuccessView(switchGroupsOutputData);

    }
}
