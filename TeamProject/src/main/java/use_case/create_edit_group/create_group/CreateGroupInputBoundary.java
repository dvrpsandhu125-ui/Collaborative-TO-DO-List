package use_case.create_edit_group.create_group;

/**
 * Input boundary for the Create Group use case.
 */

public interface CreateGroupInputBoundary {

  /**
   * Creates a new group using the supplied input data.
   *
   * @param inputData the information required to create the group
   */
  void execute(CreateGroupInputData inputData);
}
