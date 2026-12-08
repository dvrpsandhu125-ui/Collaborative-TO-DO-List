package use_case.create_edit_group.add_member;

public interface AddMemberOutputBoundary {
  void prepareSuccessView(AddMemberOutputData outputData);

  void prepareFailView(String errorMessage);

  void prepareLeaveSuccessView(String groupId);
}