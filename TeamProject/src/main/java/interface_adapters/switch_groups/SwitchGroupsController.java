package interface_adapters.switch_groups;

import use_case.manage_dashboard.switch_groups.SwitchGroupsInputBoundary;
import use_case.manage_dashboard.switch_groups.SwitchGroupsInputData;

public class SwitchGroupsController {
    /**
     * Controller for the Switch Groups Use Case.
     */
    private final SwitchGroupsInputBoundary switchGroupsUseCaseInteractor;

    public SwitchGroupsController(SwitchGroupsInputBoundary switchGroupsUseCaseInteractor) {
        this.switchGroupsUseCaseInteractor = switchGroupsUseCaseInteractor;
    }

    /**
     * Executes the Switch Groups Use Case.
     *
     * @param groupId the group the user wants to switch to.
     *
     */
    public void execute(String groupId) {
        final SwitchGroupsInputData switchGroupsInputData = new SwitchGroupsInputData(groupId);

        switchGroupsUseCaseInteractor.execute(switchGroupsInputData);

    }
}
