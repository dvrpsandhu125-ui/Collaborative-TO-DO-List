package entity;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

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

  public boolean isMember(String username) {
    return members.contains(username);
  }

  public void addMember(String username) {
    members.add(username);
  }

  public void removeMember(String username) {
    members.remove(username);
  }
}