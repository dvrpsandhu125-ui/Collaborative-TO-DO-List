package data_access;

import entity.Group;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import use_case.create_edit_group.GroupDataAccessInterface;
import use_case.manage_dashboard.switch_groups.SwitchGroupsUserDataAccessInterface;

/**
 * Provides CSV-based persistence for groups.
 *
 * <p>Stores user IDs instead of usernames to preserve group membership
 * when users change their usernames.
 *
 * <p>Group objects are reconstructed using current usernames whenever
 * they are retrieved. Changes are persisted only when save is called.
 */
public class FileGroupDataAccessObject implements
    GroupDataAccessInterface, SwitchGroupsUserDataAccessInterface {

  private static final String HEADER = "groupId,groupName,adminId,memberIds";
  private static final String SEPARATOR = ";";

  /**
   * Represents a stored group record containing user IDs.
   */
  private static class Row {
    private final String groupId;
    private final String groupName;
    private final String adminId;
    private final List<String> memberIds;

    /**
     * Initializes a stored group record.
     *
     * @param groupId the unique identifier of the group
     * @param groupName the name of the group
     * @param adminId the user ID of the group administrator
     * @param memberIds the user IDs of the group members
     */
    Row(String groupId, String groupName, String adminId, List<String> memberIds) {
      this.groupId = groupId;
      this.groupName = groupName;
      this.adminId = adminId;
      this.memberIds = memberIds;
    }
  }

  private final File csvFile;
  private final UserIdLookup users;
  private final Map<String, Row> rows = new LinkedHashMap<>();

  /**
   * Initializes the group data access object and loads existing records.
   *
   * @param csvPath the path to the CSV file
   * @param users the lookup service for usernames and user IDs
   * @throws RuntimeException if the file cannot be accessed
   *     or its header is invalid
   */
  public FileGroupDataAccessObject(String csvPath, UserIdLookup users) {
    this.csvFile = new File(csvPath);
    this.users = users;

    if (csvFile.length() == 0) {
      persist();
    } else {
      load();
    }
  }

  /**
   * Loads group records from the CSV file into memory.
   *
   * <p>Skips records with missing required fields.
   *
   * @throws UncheckedIOException if the file cannot be read
   * @throws RuntimeException if the CSV header is invalid
   */
  private void load() {
    final List<List<String>> csvRows;
    try {
      csvRows = CsvFiles.read(csvFile.toPath());
    } catch (IOException ex) {
      throw new UncheckedIOException(ex);
    }

    final String header = csvRows.isEmpty() ? "" : String.join(",", csvRows.get(0));
    if (!header.equals(HEADER)) {
      throw new RuntimeException(String.format("header should be%n: %s%n but was:%n%s",
          HEADER,
          header));
    }

    for (List<String> csvRow : csvRows.subList(1, csvRows.size())) {
      if (csvRow.size() < 4 || csvRow.get(0).isEmpty() || csvRow.get(2).isEmpty()) {
        continue;                                   // damaged row
      }
      final List<String> memberIds = new ArrayList<>();
      for (String memberId : csvRow.get(3).split(SEPARATOR)) {
        if (!memberId.isEmpty()) {
          memberIds.add(memberId);
        }
      }
      rows.put(csvRow.get(0), new Row(csvRow.get(0), csvRow.get(1), csvRow.get(2), memberIds));
    }
  }

  /**
   * Writes all stored group records to the CSV file.
   *
   * @throws UncheckedIOException if the file cannot be written
   */
  private void persist() {
    final List<List<String>> csvRows = new ArrayList<>();
    csvRows.add(Arrays.asList(HEADER.split(",")));
    for (Row row : rows.values()) {
      csvRows.add(Arrays.asList(row.groupId, row.groupName, row.adminId,
          String.join(SEPARATOR, row.memberIds)));
    }
    try {
      CsvFiles.write(csvFile.toPath(), csvRows);
    } catch (IOException ex) {
      throw new UncheckedIOException(ex);
    }
  }

  /**
   * Saves a group by converting its usernames into user IDs.
   *
   * <p>Restores the previous in-memory record if persistence fails.
   *
   * @param group the group to save
   * @throws IllegalArgumentException if the administrator or a member
   *     is unknown or has an invalid user ID
   * @throws RuntimeException if the file cannot be written
   */
  @Override
  public void save(Group group) {
    final String adminId = idOrFail(group.getAdminUsername());
    final List<String> memberIds = new ArrayList<>();
    for (String username : group.getMembers()) {
      memberIds.add(idOrFail(username));
    }

    final Row previous = rows.put(group.getId(), new Row(group.getId(),
        group.getName(),
        adminId,
        memberIds));
    try {
      persist();
    } catch (RuntimeException ex) {
      if (previous == null) {
        rows.remove(group.getId());
      } else {
        rows.put(group.getId(), previous);
      }
      throw ex;
    }
  }

  /**
   * Retrieves and validates the user ID associated with a username.
   *
   * @param username the username to look up
   * @return the corresponding user ID
   * @throws IllegalArgumentException if the user is unknown
   *     or the user ID contains the separator
   */
  private String idOrFail(String username) {
    final String userId = users.idOf(username);
    if (userId == null) {
      throw new IllegalArgumentException("Unknown user: " + username);
    }
    if (userId.contains(SEPARATOR)) {
      throw new IllegalArgumentException("User ids cannot contain '" + SEPARATOR + "'.");
    }
    return userId;
  }

  /**
   * Retrieves a group using its unique identifier.
   *
   * @param groupId the unique identifier of the group
   * @return the reconstructed group, or null if the group does not exist
   *     or its administrator cannot be resolved
   */
  @Override
  public Group get(String groupId) {
    final Row row = rows.get(groupId);
    return row == null ? null : toGroup(row);
  }

  /**
   * Retrieves a group for the switch groups use case.
   *
   * @param groupId the unique identifier of the group
   * @return the group, or null if it cannot be retrieved
   */
  public Group getGroup(String groupId) {
    return get(groupId);
  }

  /**
   * Retrieves all groups containing the specified user as a member.
   *
   * @param username the username of the member
   * @return a list of groups associated with the member
   */
  @Override
  public List<Group> getGroupsByMember(String username) {
    final List<Group> result = new ArrayList<>();
    final String userId = users.idOf(username);
    if (userId == null) {
      return result;
    }
    for (Row row : rows.values()) {
      if (row.memberIds.contains(userId)) {
        final Group group = toGroup(row);
        if (group != null) {
          result.add(group);
        }
      }
    }
    return result;
  }

  /**
   * Retrieves group identifiers and names for the specified user.
   *
   * <p>Includes groups in which the user is a member or administrator.
   *
   * @param username the username of the user
   * @return a map of group identifiers to group names
   */
  @Override
  public Map<String, String> getGroupsForUser(String username) {
    Map<String, String> result = new LinkedHashMap<>();

    final String userId = users.idOf(username);
    if (userId == null) {
      return result;
    }

    for (Row row : rows.values()) {
      if (row.memberIds.contains(userId)
          || row.adminId.equals(userId)) {
        result.put(row.groupId, row.groupName);
      }
    }

    return result;
  }

  /**
   * Reconstructs a group using the current usernames of its members.
   *
   * <p>Excludes members whose user accounts cannot be resolved.
   *
   * @param row the stored group record
   * @return the reconstructed group, or null if the administrator
   *     cannot be resolved
   */
  private Group toGroup(Row row) {
    final String adminName = users.nameOf(row.adminId);
    if (adminName == null) {
      return null;                                    // the admin's account is gone
    }
    final Group group = new Group(row.groupId, row.groupName, adminName);
    for (String memberId : row.memberIds) {
      final String name = users.nameOf(memberId);
      if (name != null) {
        group.addMember(name);
      }
    }
    return group;
  }
}