package use_case.manage_dashboard.switch_groups;

/**
 * Defines the output boundary for the Switch Groups use case.
 */
public interface SwitchGroupsOutputBoundary {

  /**
   * Prepares the success view for the Switch Groups Use Case.
   *
   * @param outputData the output data.
   */
  void prepareSuccessView(SwitchGroupsOutputData outputData);
}
