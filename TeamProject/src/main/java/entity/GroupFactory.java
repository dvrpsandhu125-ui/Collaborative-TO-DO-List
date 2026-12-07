package entity;

public class GroupFactory {
  public Group create(String groupName, String groupId) {
    return new Group(groupName, groupId);
  }
}
