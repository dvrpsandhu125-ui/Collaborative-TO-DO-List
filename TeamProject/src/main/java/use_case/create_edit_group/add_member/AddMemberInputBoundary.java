package use_case.create_edit_group.add_member;

public interface AddMemberInputBoundary {
  void execute(AddMemberInputData inputData);
  void leaveGroup(String requesterUsername, String groupId);
}