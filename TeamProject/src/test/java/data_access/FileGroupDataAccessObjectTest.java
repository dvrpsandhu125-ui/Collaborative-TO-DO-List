package data_access;

import entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class FileGroupDataAccessObjectTest {

    /** Fake user directory: user id -> username. Renaming = changing the value. */
    private static class FakeUsers implements UserIdLookup {
        final Map<String, String> idToName = new HashMap<>();

        @Override
        public String idOf(String username) {
            for (Map.Entry<String, String> e : idToName.entrySet()) {
                if (e.getValue().equals(username)) {
                    return e.getKey();
                }
            }
            return null;
        }

        @Override
        public String nameOf(String userId) { return idToName.get(userId); }
    }

    @TempDir
    Path tempDir;

    private FakeUsers users;

    @BeforeEach
    void setUp() {
        users = new FakeUsers();
        users.idToName.put("u1", "alice");
        users.idToName.put("u2", "bob");
        users.idToName.put("u3", "carol");
    }

    private String file() { return tempDir.resolve("groups.csv").toString(); }

    private FileGroupDataAccessObject dao() { return new FileGroupDataAccessObject(file(), users); }

    private String fileText() throws IOException {
        return new String(Files.readAllBytes(tempDir.resolve("groups.csv")), StandardCharsets.UTF_8);
    }

    @Test
    void newFileGetsTheHeaderTest() throws IOException {
        dao();

        assertEquals("groupId,groupName,adminId,memberIds\n", fileText());
    }

    @Test
    void savedGroupSurvivesRestartTest() {
        final Group group = new Group("Study Group", "alice");
        group.addMember("bob");
        group.addMember("carol");
        dao().save(group);

        final Group loaded = dao().get(group.getId());

        assertNotNull(loaded);
        assertEquals("Study Group", loaded.getName());
        assertEquals("alice", loaded.getAdminUsername());
        assertEquals(Arrays.asList("alice", "bob", "carol"), new ArrayList<>(loaded.getMembers()));
    }

    @Test
    void fileStoresIdsNotUsernamesTest() throws IOException {
        final Group group = new Group("Study Group", "alice");
        group.addMember("bob");
        dao().save(group);

        final String text = fileText();
        assertTrue(text.contains("u1"));
        assertTrue(text.contains("u1;u2"));
        assertFalse(text.contains("alice"));
        assertFalse(text.contains("bob"));
    }

    @Test
    void renamedUserStaysInTheirGroupsTest() {
        final Group group = new Group("Study Group", "alice");
        group.addMember("bob");
        final FileGroupDataAccessObject dao = dao();
        dao.save(group);

        users.idToName.put("u2", "bobby");               // bob renames himself

        final Group sameSession = dao.get(group.getId());
        assertTrue(sameSession.isMember("bobby"));
        assertFalse(sameSession.isMember("bob"));
        assertEquals(1, dao.getGroupsByMember("bobby").size());
        assertTrue(dao.getGroupsByMember("bob").isEmpty());

        assertTrue(dao().get(group.getId()).isMember("bobby"));        // and after a restart
    }

    @Test
    void renamedAdminKeepsAdminRoleTest() {
        final Group group = new Group("Study Group", "alice");
        final FileGroupDataAccessObject dao = dao();
        dao.save(group);

        users.idToName.put("u1", "alice2");

        assertEquals("alice2", dao.get(group.getId()).getAdminUsername());
    }

    @Test
    void renameAndAddMemberArePersistedWithoutDuplicatesTest() {
        final FileGroupDataAccessObject dao = dao();
        final Group group = new Group("Old", "alice");
        dao.save(group);

        final Group loaded = dao.get(group.getId());          // what the interactors do: get, change, save
        loaded.setName("New");
        loaded.addMember("bob");
        dao.save(loaded);

        final FileGroupDataAccessObject reloaded = dao();
        assertEquals("New", reloaded.get(group.getId()).getName());
        assertTrue(reloaded.get(group.getId()).isMember("bob"));
        assertEquals(1, reloaded.getGroupsByMember("alice").size());
    }

    @Test
    void changesWithoutSaveAreNotPersistedTest() {
        final FileGroupDataAccessObject dao = dao();
        final Group group = new Group("Study", "alice");
        dao.save(group);

        dao.get(group.getId()).addMember("bob");               // never saved

        assertFalse(dao.get(group.getId()).isMember("bob"));
    }

    @Test
    void getGroupsByMemberOnlyReturnsTheirGroupsTest() {
        final FileGroupDataAccessObject dao = dao();
        final Group g1 = new Group("G1", "alice");
        final Group g2 = new Group("G2", "bob");
        g2.addMember("alice");
        final Group g3 = new Group("G3", "carol");
        dao.save(g1);
        dao.save(g2);
        dao.save(g3);

        final List<String> names = dao.getGroupsByMember("alice").stream()
                .map(Group::getName).collect(Collectors.toList());

        assertEquals(Arrays.asList("G1", "G2"), names);
        assertEquals(1, dao.getGroupsByMember("carol").size());
        assertTrue(dao.getGroupsByMember("nobody").isEmpty());
        assertTrue(dao.getGroupsByMember(null).isEmpty());
    }

    @Test
    void unknownUserCannotBeSavedTest() throws IOException {
        final FileGroupDataAccessObject dao = dao();
        final Group group = new Group("G", "alice");
        group.addMember("ghost");

        assertThrows(IllegalArgumentException.class, () -> dao.save(group));
        assertNull(dao.get(group.getId()));
        assertEquals("groupId,groupName,adminId,memberIds\n", fileText());
    }

    @Test
    void separatorInUserIdIsRejectedTest() {
        users.idToName.put("bad;id", "eve");
        final Group group = new Group("G", "alice");
        group.addMember("eve");

        assertThrows(IllegalArgumentException.class, () -> dao().save(group));
    }

    @Test
    void memberWhoseAccountIsGoneIsLeftOutTest() {
        final Group group = new Group("G", "alice");
        group.addMember("bob");
        final FileGroupDataAccessObject dao = dao();
        dao.save(group);

        users.idToName.remove("u2");

        final Group loaded = dao.get(group.getId());
        assertEquals(Arrays.asList("alice"), new ArrayList<>(loaded.getMembers()));
    }

    @Test
    void groupWhoseAdminIsGoneIsNotReturnedTest() {
        final Group group = new Group("G", "alice");
        group.addMember("bob");
        final FileGroupDataAccessObject dao = dao();
        dao.save(group);

        users.idToName.remove("u1");

        assertNull(dao.get(group.getId()));
        assertTrue(dao.getGroupsByMember("bob").isEmpty());
    }

    @Test
    void specialCharactersInNameSurviveTest() {
        final Group group = new Group("Mom, Dad & \"The Kids\"", "alice");
        dao().save(group);

        assertEquals("Mom, Dad & \"The Kids\"", dao().get(group.getId()).getName());
    }

    @Test
    void failedWriteKeepsThePreviousStateTest() throws IOException {
        final Path folder = Files.createDirectory(tempDir.resolve("sub"));
        final FileGroupDataAccessObject dao = new FileGroupDataAccessObject(folder.resolve("g.csv").toString(), users);
        final Group group = new Group("Keep", "alice");
        dao.save(group);

        Files.delete(folder.resolve("g.csv"));
        Files.delete(folder);                                  // the location disappears

        final Group renamed = dao.get(group.getId());
        renamed.setName("Changed");
        assertThrows(RuntimeException.class, () -> dao.save(renamed));
        assertEquals("Keep", dao.get(group.getId()).getName());

        final Group fresh = new Group("New", "bob");
        assertThrows(RuntimeException.class, () -> dao.save(fresh));
        assertNull(dao.get(fresh.getId()));
    }

    @Test
    void wrongHeaderThrowsTest() throws IOException {
        Files.write(tempDir.resolve("groups.csv"), "id,name\n".getBytes(StandardCharsets.UTF_8));

        assertThrows(RuntimeException.class, this::dao);
    }

    @Test
    void damagedRowsAreSkippedTest() throws IOException {
        Files.write(tempDir.resolve("groups.csv"), ("groupId,groupName,adminId,memberIds\n"
                + "good-id,Good,u1,u1;u2\n"
                + "broken-row\n"
                + "no-admin,Bad,,\n").getBytes(StandardCharsets.UTF_8));

        final FileGroupDataAccessObject dao = dao();

        assertNotNull(dao.get("good-id"));
        assertTrue(dao.get("good-id").isMember("bob"));
        assertNull(dao.get("broken-row"));
        assertNull(dao.get("no-admin"));
    }

    @Test
    void unwritableLocationThrowsTest() {
        assertThrows(RuntimeException.class, () ->
                new FileGroupDataAccessObject(tempDir.resolve("missing-folder").resolve("groups.csv").toString(), users));
    }
}