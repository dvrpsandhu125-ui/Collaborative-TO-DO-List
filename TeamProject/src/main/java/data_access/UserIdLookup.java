package data_access;

/**
 * Translates between usernames (used by the group code) and user ids (stored in the file).
 */
public interface UserIdLookup {

  /**
   * Retrieves the user identifier associated with a username.
   *
   * @param username the username of the user
   * @return the user's identifier, or null if no user has this username
   */
  String idOf(String username);

  /**
   * Retrieves the current username associated with a user identifier.
   *
   * @param userId the identifier of the user
   * @return the user's current username, or null if no user has this identifier
   */
  String nameOf(String userId);
}