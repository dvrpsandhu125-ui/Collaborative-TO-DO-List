package entity;

import java.util.UUID;

/**
 * Factory for creating CommonUser objects.
 */
public class UserFactory {

    public static final String DEFAULT_COLOR = "#000000";



    // For creating new user
    public User create(String name, String password) {

        return new User(UUID.randomUUID().toString(), name, password, DEFAULT_COLOR);
    }

    // For editing user
    public User create (String userId, String name, String password, String color) {
        return new User(userId, name, password, color);
    }
}