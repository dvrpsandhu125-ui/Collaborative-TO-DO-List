package data_access;

import entity.Group;
import use_case.create_edit_group.GroupDataAccessInterface;
import use_case.manage_dashboard.switch_groups.SwitchGroupsUserDataAccessInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;

public class InMemoryGroupDataAccessObject implements GroupDataAccessInterface, SwitchGroupsUserDataAccessInterface {
    private final Map<String, Group> groups = new HashMap<>();

    @Override
    public void save(Group group) {
        groups.put(group.getId(), group);
    }

    @Override
    public Group get(String groupId) { return groups.get(groupId); }
  
    @Override
    public Group getGroup(String groupId) {
        return groups.get(groupId);
    }

    @Override
    public Map<String, String> getGroupsForUser(String username) {
        Map<String, String> userGroups = new LinkedHashMap<>();

        for (Group group : groups.values()) {
            if (group.isMember(username)) {
                userGroups.put(group.getId(), group.getName());
            }
        }

        return userGroups;
    }
    @Override
    public List<Group> getGroupsByMember(String username) {
        List<Group> userGroups = new ArrayList<>();

        for (Group group : groups.values()) {
            if (group.isMember(username)) {
                userGroups.add(group);
            }
        }

        return userGroups;
    }
}
