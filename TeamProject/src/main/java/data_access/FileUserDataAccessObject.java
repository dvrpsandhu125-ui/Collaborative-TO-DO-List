package data_access;

import entity.User;
import entity.UserFactory;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import use_case.change_password.ChangePasswordUserDataAccessInterface;
import use_case.create_edit_group.UserLookupInterface;
import use_case.login.LoginUserDataAccessInterface;
import use_case.logout.LogoutUserDataAccessInterface;
import use_case.manage_dashboard.edit_color.EditColorUserDataAccessInterface;
import use_case.manage_dashboard.edit_name.EditNameUserDataAccessInterface;
import use_case.manage_dashboard.edit_password.EditPasswordUserDataAccessInterface;
import use_case.signup.SignupUserDataAccessInterface;

/**
 * DAO for user data implemented using a File to persist the data.
 */
public class FileUserDataAccessObject implements
    SignupUserDataAccessInterface,
    LoginUserDataAccessInterface,
    UserLookupInterface,
    ChangePasswordUserDataAccessInterface,
    LogoutUserDataAccessInterface,
    EditColorUserDataAccessInterface,
    EditPasswordUserDataAccessInterface,
    EditNameUserDataAccessInterface,
    UserIdLookup {

  private static final String HEADER = "userId,username,password,color";

  private final File csvFile;
  private final Map<String, Integer> headers = new LinkedHashMap<>();
  private final Map<String, User> accounts = new HashMap<>();

  private String currentUserId;

  /**
   * Construct this DAO for saving to and reading from a local file.
   *
   * @param csvPath     the path of the file to save to
   * @param userFactory factory for creating user objects
   * @throws RuntimeException if there is an IOException when accessing the file
   */
  public FileUserDataAccessObject(String csvPath, UserFactory userFactory) {

    csvFile = new File(csvPath);
    headers.put("userId", 0);
    headers.put("username", 1);
    headers.put("password", 2);
    headers.put("color", 3);

    if (csvFile.length() == 0) {
      save();
    } else {

      try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
        final String header = reader.readLine();

        if (!header.equals(HEADER)) {
          throw new RuntimeException(String.format(
              "header should be%n: %s%n but was:%n%s", HEADER, header));
        }

        String row;
        while ((row = reader.readLine()) != null) {
          final String[] col = row.split(",");
          final String userId = String.valueOf(col[headers.get("userId")]);
          final String username = String.valueOf(col[headers.get("username")]);
          final String password = String.valueOf(col[headers.get("password")]);
          final String color = String.valueOf(col[headers.get("color")]);
          final User user = userFactory.create(userId, username, password, color);
          accounts.put(userId, user);
        }
      } catch (IOException ex) {
        throw new RuntimeException(ex);
      }
    }

    initializeDefaultUsers();
  }

  /**
   * Writes all user accounts from memory to the CSV file.
   *
   * @throws RuntimeException if the file cannot be written
   */
  private void save() {
    final BufferedWriter writer;
    try {
      writer = new BufferedWriter(new FileWriter(csvFile));
      writer.write(String.join(",", headers.keySet()));
      writer.newLine();

      for (User user : accounts.values()) {
        final String line = String.format("%s,%s,%s,%s",
            user.getUserId(), user.getName(), user.getPassword(), user.getColor());
        writer.write(line);
        writer.newLine();
      }

      writer.close();

    } catch (IOException ex) {
      throw new RuntimeException(ex);
    }
  }

  /**
   * Saves a user account and persists the updated records.
   *
   * @param user the user to save
   */
  @Override
  public void save(User user) {
    accounts.put(user.getUserId(), user);
    this.save();
  }

  /**
   * Retrieves a user by username.
   *
   * @param username the username to search for
   * @return the matching user, or null if not found
   */
  @Override
  public User getByUsername(String username) {
    for (User user : accounts.values()) {
      if (user.getName().equals(username)) {
        return user;
      }
    }
    return null;
  }

  /**
   * Returns the identifier of the currently logged-in user.
   *
   * @return the current user ID
   */
  @Override
  public String getCurrentUserId() {
    return currentUserId;
  }

  /**
   * Updates the identifier of the currently logged-in user.
   *
   * @param userId the current user ID
   */
  @Override
  public void setCurrentUserId(String userId) {
    this.currentUserId = userId;
  }

  /**
   * Retrieves a user by their unique identifier.
   *
   * @param userId the unique identifier of the user
   * @return the matching user, or null if not found
   */
  @Override
  public User get(String userId) {
    return accounts.get(userId);
  }

  /**
   * Persists the user's updated password.
   *
   * @param user the user with the updated password
   */
  @Override
  public void updatePassword(User user) {
    accounts.put(user.getUserId(), user);
    save();
  }

  /**
   * Updates an existing user account.
   *
   * @param user the updated user
   */
  @Override
  public void update(User user) {
    accounts.put(user.getUserId(), user);
    save();
  }

  /**
   * Persists the user's updated profile color.
   *
   * @param user the user with the updated color
   */
  @Override
  public void updateColor(User user) {
    accounts.put(user.getUserId(), user);
    save();
  }

  @Override
  public void changePassword(User user) {
    // Replace the User object in the map
    accounts.put(user.getUserId(), user);
    save();
  }

  @Override
  public boolean usernameTaken(String username) {
    return existsByName(username);
  }

  @Override
  public boolean existsByName(String username) {
    for (User user : accounts.values()) {
      if (user.getName().equals(username)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean existsByUsername(String username) {
    for (User user : accounts.values()) {
      if (user.getName().equals(username)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public String idOf(String username) {
      final User user = getByUsername(username);
      return user == null ? null : user.getUserId();
  }

  @Override
  public String nameOf(String userId) {
      final User user = accounts.get(userId);
      return user == null ? null : user.getName();
  }

  private void initializeDefaultUsers() {
    createDefaultUser("Alice");
    createDefaultUser("Bob");
    createDefaultUser("Charlie");
    createDefaultUser("David");
  }

  private void createDefaultUser(String username) {
    if (!existsByName(username)) {
      User user = new User(
          UUID.randomUUID().toString(),
          username,
          "demo123",
          "#000000"
      );

      save(user);
    }
  }
}