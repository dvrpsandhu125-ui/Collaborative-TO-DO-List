package data_access;

import entity.User;
import java.util.function.Function;

/**
 * Connects the group data access object to the user data access object.
 *
 * <p>Supports retrieving user identifiers from usernames and usernames
 * from user identifiers.
 */
public class UserIdLookupAdapter implements UserIdLookup {
  private final Function<String, User> byId;
  private final Function<String, User> byUsername;

  /**
   * Constructs an adapter for looking up user information.
   *
   * @param byId the function used to retrieve a user by identifier
   * @param byUsername the function used to retrieve a user by username
   */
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