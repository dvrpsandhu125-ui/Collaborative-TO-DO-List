package data_access;

import entity.Group;
import java.util.HashMap;
import java.util.Map;

public class InMemoryGroupDataAccessObject implements GroupDataAccessInterface {
    private final Map<String, Group> groups = new HashMap<>();

    @Override
    public void save(Group group) { groups.put(group.getId(), group); }

    @Override
    public Group get(String groupId) { return groups.get(groupId); }
}
