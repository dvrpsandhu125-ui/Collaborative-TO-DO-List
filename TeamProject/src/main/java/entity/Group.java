package entity;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Represents a group containing an administrator and a collection of members.
 */
public class Group {
  public static final int MAX_NAME_LENGTH = 50;

  private final String id;
  private final String adminUsername;
  private final Set<String> members = new LinkedHashSet<>();
  private String name;

  /**
   * Creates a new group; the creator is the admin and first member.
   */
  public Group(String name, String adminUsername) {
    this(UUID.randomUUID().toString(), name, adminUsername);
  }

  /**
   * Creates a new group with a generated identifier.
   *
   * <p>The creator becomes the administrator and first member of the group.
   *
   * @param name the name of the group
   * @param adminUsername the username of the group administrator
   */
  public Group(String id, String name, String adminUsername) {
    this.id = id;
    this.name = name;
    this.adminUsername = adminUsername;
    this.members.add(adminUsername);
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getAdminUsername() {
    return adminUsername;
  }

  public Set<String> getMembers() {
    return Collections.unmodifiableSet(members);
  }

  public void setName(String name) {
    this.name = name;
  }

  /**
   * Determines whether a user belongs to the group.
   *
   * @param username the username to check
   * @return true if the user is a group member, otherwise false
   */
  public boolean isMember(String username) {
    return members.contains(username);
  }

  /**
   * Adds a user to the group.
   *
   * @param username the username of the member to add
   */
  public void addMember(String username) {
    members.add(username);
  }

  /**
   * Removes a user from the group.
   *
   * @param username the username of the member to remove
   */
  public void removeMember(String username) {
    members.remove(username);
  }
}