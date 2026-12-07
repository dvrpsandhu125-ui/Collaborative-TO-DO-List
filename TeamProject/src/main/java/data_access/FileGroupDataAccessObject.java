package data_access;

import entity.Group;
import use_case.create_edit_group.GroupDataAccessInterface;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Groups persisted in a CSV file, in the style of FileUserDataAccessObject.
 *
 * The group entity and use cases keep working with usernames. This DAO stores USER IDS in the file and
 * translates with a UserIdLookup every time it reads or writes, so renaming a user does not drop them from
 * their groups. Row format: groupId,groupName,adminId,memberIds   (memberIds joined with ';').
 *
 * get(...) returns a fresh Group each time, built from the stored ids and the users' current usernames.
 * Changes only persist when save(group) is called, which is what the interactors already do.
 */
public class FileGroupDataAccessObject implements GroupDataAccessInterface {

    private static final String HEADER = "groupId,groupName,adminId,memberIds";
    private static final String SEPARATOR = ";";

    /** One stored row: ids only, no usernames. */
    private static class Row {
        private final String groupId;
        private final String groupName;
        private final String adminId;
        private final List<String> memberIds;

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
     * @param csvPath the path of the file to save to
     * @param users translates usernames to ids and back
     * @throws RuntimeException if the file cannot be accessed or its header is wrong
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

    private void load() {
        final List<List<String>> csvRows;
        try {
            csvRows = CsvFiles.read(csvFile.toPath());
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }

        final String header = csvRows.isEmpty() ? "" : String.join(",", csvRows.get(0));
        if (!header.equals(HEADER)) {
            throw new RuntimeException(String.format("header should be%n: %s%n but was:%n%s", HEADER, header));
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
     * @throws IllegalArgumentException if the admin or a member is not a known user (nothing is saved)
     * @throws RuntimeException if the file cannot be written (the previous state is kept)
     */
    @Override
    public void save(Group group) {
        final String adminId = idOrFail(group.getAdminUsername());
        final List<String> memberIds = new ArrayList<>();
        for (String username : group.getMembers()) {
            memberIds.add(idOrFail(username));
        }

        final Row previous = rows.put(group.getId(), new Row(group.getId(), group.getName(), adminId, memberIds));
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

    @Override
    public Group get(String groupId) {
        final Row row = rows.get(groupId);
        return row == null ? null : toGroup(row);
    }

    /** Same as get; the name SwitchGroupsUserDataAccessInterface expects. */
    public Group getGroup(String groupId) {
        return get(groupId);
    }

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

    /** Builds a Group with current usernames; members whose account no longer resolves are left out. */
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
