package entity;

/**
 * A simple entity representing a user. Users have a username and password..
 */
public class User {

    private final String userId;
    private final String name;
    private final String password;
    private final String color;

    /**
     * Creates a new user with the given non-empty name and non-empty password.
     *
     * @param userId   the user ID
     * @param name     the username
     * @param password the password
     * @param color    the color
     * @throws IllegalArgumentException if the password, name, color are empty
     */
    public User(String userId, String name, String password, String color) {
        if ("".equals(userId)) {
            throw new IllegalArgumentException("User ID cannot be empty");
        }
        if ("".equals(name)) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if ("".equals(password)) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        if ("".equals(color)) {
            throw new IllegalArgumentException("Color cannot be empty");
        }
        this.userId = userId;
        this.name = name;
        this.password = password;
        this.color = color;
    }

    public String getUserId() { return userId; }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getColor() {
        return color;
    }

}