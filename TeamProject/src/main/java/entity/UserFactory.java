package entity;

/**
 * Factory for creating CommonUser objects.
 */
public class UserFactory {

    String DEFAULT_COLOR = "#000000";

    // For creating new user
    public User create(String name, String password) {

        return new User(name, password, DEFAULT_COLOR);
    }

    // For editing user
    public User create (String name, String password, String color) {
        return new User(name, password, color);
    }
}