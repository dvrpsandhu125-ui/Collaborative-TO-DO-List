package use_case.create_edit_group;

import entity.Group;

import java.util.Map;

import java.util.List;

public interface GroupDataAccessInterface {
  void save(Group group);

  /**
   * @return the group, or null if no group has this id.
   */
  Group get(String groupId);

  List<Group> getGroupsByMember(String username);

  Map<String, String> getGroupsForUser(String username);
}
