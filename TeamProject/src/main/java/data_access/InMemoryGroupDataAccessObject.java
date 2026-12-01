package data_access;

import entity.Group;
import use_case.manage_dashboard.switch_groups.SwitchGroupsUserDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

public class InMemoryGroupUserDataAccessObject implements SwitchGroupsUserDataAccessInterface{

    private final Map<Integer, Group> groups = new HashMap<>();

    public void save(Group group) {
        groups.put(group.getGroupId(), group);
    }

    @Override
    public Group getGroup(int groupId) {
        return groups.get(groupId);
    }
}
