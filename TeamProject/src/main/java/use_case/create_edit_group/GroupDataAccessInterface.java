package use_case.create_edit_group;

import entity.Group;
import java.util.List;
import java.util.Map;

/**
 * Data access interface for managing groups.
 */

public interface GroupDataAccessInterface {
  /**
   * Saves a group to the data store.
   *
   * @param group the group to save
   */
  void save(Group group);

  /**
   * Retrieves a group by its ID.
   *
   * @param groupId the identifier of the group
   * @return the group, or null if no group has this ID
   */
  Group get(String groupId);

  /**
   * Retrieves all groups that a user belongs to.
   *
   * @param username the username of the member
   * @return a list of groups the user belongs to
   */

  List<Group> getGroupsByMember(String username);

  /**
   * Retrieves the IDs and names of all groups a user belongs to.
   *
   * @param username the username of the member
   * @return a map of group IDs to group names
   */

  Map<String, String> getGroupsForUser(String username);
}
