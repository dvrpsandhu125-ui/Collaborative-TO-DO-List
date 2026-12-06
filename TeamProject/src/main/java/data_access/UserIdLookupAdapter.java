package data_access;

import entity.User;

import java.util.function.Function;

/**
 * Connects the group DAO to user DAO:
 *   new UserIdLookupAdapter(userDao::get, userDao::getByUsername)
 * (FileUserDataAccessObject.get(userId) and getByUsername(username) both return a User, or null.)
 */
public class UserIdLookupAdapter implements UserIdLookup {
    private final Function<String, User> byId;
    private final Function<String, User> byUsername;

    public UserIdLookupAdapter(Function<String, User> byId, Function<String, User> byUsername) {
        this.byId = byId;
        this.byUsername = byUsername;
    }

    @Override
    public String idOf(String username) {
        final User user = username == null ? null : byUsername.apply(username);
        return user == null ? null : user.getUserId();
    }

    @Override
    public String nameOf(String userId) {
        final User user = userId == null ? null : byId.apply(userId);
        return user == null ? null : user.getName();
    }
}

