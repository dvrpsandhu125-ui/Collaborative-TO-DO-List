package use_case.manage_dashboard.switch_groups;

import entity.Group;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements the Switch Groups use case.
 */
public class SwitchGroupsInteractor implements SwitchGroupsInputBoundary {

  private final SwitchGroupsUserDataAccessInterface groupDataAccessObject;
  private final SwitchGroupsOutputBoundary groupPresenter;

  /**
   * Creates a SwitchGroupsInteractor.
   *
   * @param groupDataAccessObject provides access to group data
   * @param groupPresenter presents the result of the switch groups operation
   */
  public SwitchGroupsInteractor(SwitchGroupsUserDataAccessInterface groupDataAccessObject,
                                SwitchGroupsOutputBoundary groupPresenter) {
    this.groupDataAccessObject = groupDataAccessObject;
    this.groupPresenter = groupPresenter;
  }

  @Override
  public void execute(SwitchGroupsInputData switchGroupsInputData) {
    // simply return the group that is selected


    Group groupSelected = groupDataAccessObject.getGroup(switchGroupsInputData.getGroupId());
    if (groupSelected != null) {

      List<String> members =
          new ArrayList<>(groupSelected.getMembers());

      final SwitchGroupsOutputData switchGroupsOutputData =
          new SwitchGroupsOutputData(
              groupSelected.getId(),
              groupSelected.getName(),
              members
          );
      groupPresenter.prepareSuccessView(switchGroupsOutputData);

    }
  }
}