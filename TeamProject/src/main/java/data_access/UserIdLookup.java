package data_access;

/**
 * Translates between usernames (used by the group code) and user ids (stored in the file).
 */
public interface UserIdLookup {
  /**
   * @return the user's id, or null if no user has this username.
   */
  String idOf(String username);

  /**
   * @return the user's current username, or null if no user has this id.
   */
  String nameOf(String userId);
}
