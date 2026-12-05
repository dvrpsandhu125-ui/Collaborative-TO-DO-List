package entity;

/**
 * Factory for creating CommonUser objects.
 */
public class UserFactory {

    public User create(String name, String password, String color) {
        return new User(name, password, color);
    }
}