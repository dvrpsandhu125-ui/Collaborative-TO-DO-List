package entity;

import java.util.UUID;

/**
 * Factory for creating CommonUser objects.
 */
public class UserFactory {

  public static final String DEFAULT_COLOR = "#000000";

  /**
   * Creates a new user with a generated identifier and default color.
   *
   * @param name the username of the new user
   * @param password the password of the new user
   * @return the newly created user
   */
  public User create(String name, String password) {

    return new User(UUID.randomUUID().toString(), name, password, DEFAULT_COLOR);
  }

  /**
   * Creates a user with the specified identifier and profile information.
   *
   * @param userId the unique identifier of the existing user
   * @param name the username of the user
   * @param password the password of the user
   * @param color the profile color of the user
   * @return the user with the specified profile information
   */
  public User create(String userId, String name, String password, String color) {
    return new User(userId, name, password, color);
  }
}