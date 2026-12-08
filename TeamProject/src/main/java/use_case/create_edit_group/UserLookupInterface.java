package use_case.create_edit_group;

/**
 * Provides functionality for looking up users.
 */
public interface UserLookupInterface {
  /**
   * Checks whether a user with the specified username exists.
   *
   * @param username the username to look up
   * @return true if the user exists, false otherwise
   */
  boolean existsByUsername(String username);
}

