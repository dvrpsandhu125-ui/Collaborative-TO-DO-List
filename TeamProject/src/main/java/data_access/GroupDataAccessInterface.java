package data_access;

import entity.Group;

public interface GroupDataAccessInterface {
    void save(Group group);

    /** @return the group, or null if no group has this id. */
    Group get(String groupId);
}
