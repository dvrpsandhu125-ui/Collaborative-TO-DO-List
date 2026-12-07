package data_access;

import entity.AvailabilityPoll;
import entity.AvailabilityVote;
import entity.PollOption;
import entity.User;
import entity.Task;
import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Data persistence class for polls.
 **/

public class FilePollsDataAccessObject implements PollDataAccessInterface {

    private static final String POLLS_HEADER =
            "pollId,title,taskId,creatorId,closed,confirmedOptionId";
    private static final String OPTIONS_HEADER = "pollId,optionId,dateTime";
    private static final String VOTES_HEADER = "pollId,optionId,userId";

    private final File pollsFile;
    private final File optionsFile;
    private final File votesFile;
    private final Map<Integer, AvailabilityPoll> polls = new HashMap<>();
    private final FileUserDataAccessObject userDataAccessObject;
    private final FileTaskDataAccessObject taskDataAccessObject;

    /**
     * Construct this DAO for saving to and reading from a local file.
     *
     * @param pollsPath the path of the polls file to save to
     * @param optionsPath the path of the options file to save to
     * @param votesPath the path of the votes file to save to
     * @param userDataAccessObject used to turn saved vote user IDs into user objects
     * @param taskDataAccessObject used to turn saved availability poll task IDs into task objects
     * @throws RuntimeException if there is an IOException when accessing the file
     *
     */
    public FilePollsDataAccessObject(String pollsPath, String optionsPath, String votesPath,
                                     FileUserDataAccessObject userDataAccessObject,
                                     FileTaskDataAccessObject taskDataAccessObject) {

        pollsFile = new File(pollsPath);
        optionsFile = new File(optionsPath);
        votesFile = new File(votesPath);

        this.userDataAccessObject = userDataAccessObject;
        this.taskDataAccessObject = taskDataAccessObject;

        final Map<Integer, Boolean> closedById = new HashMap<>();
        final Map<Integer, Integer> confirmedById = new HashMap<>();
        for (String[] col : readRows(pollsFile, POLLS_HEADER)) {
            final int pollId = Integer.parseInt(col[0]);
            final String title = col[1];
            final Task task = taskDataAccessObject.getTask(Integer.parseInt(col[2]));
            final User creator = userDataAccessObject.get(col[3]);

            polls.put(pollId, new AvailabilityPoll(pollId, title, task, creator));
            closedById.put(pollId, Boolean.parseBoolean(col[4]));
            if (!col[5].isEmpty()) {
                confirmedById.put(pollId, Integer.parseInt(col[5]));
            }
        }

        final Map<String, PollOption> optionsByKey = new HashMap<>();
        for (String[] col: readRows(optionsFile, OPTIONS_HEADER)) {
            final int pollId = Integer.parseInt(col[0]);
            final int optionId = Integer.parseInt(col[1]);
            final PollOption option = new PollOption(optionId, LocalDateTime.parse(col[2]));

            polls.get(pollId).addOption(option);
            optionsByKey.put(pollId + ":" + optionId, option);
        }

        for(String[] col : readRows(votesFile, VOTES_HEADER)) {
            final int pollId = Integer.parseInt(col[0]);
            final PollOption option = optionsByKey.get(col[0] + ":" + col[1]);
            final User voter = userDataAccessObject.get(col[2]);

            polls.get(pollId).submitVote(voter, option);
        }

        for (AvailabilityPoll poll : polls.values()) {
            final Integer confirmedId = confirmedById.get(poll.getPollId());
            if (confirmedId != null) {
                poll.confirmOption(poll.getCreator(), optionsByKey.get(poll.getPollId() + ":" + confirmedId));
            }
            else if (closedById.get(poll.getPollId())) {
                poll.closePoll(poll.getCreator());
            }
        }

    }

    private List<String[]> readRows(File file, String expectedHeader) {
        final List<String[]> rows = new ArrayList<>();

        if (file.length() == 0) {
            writeLines(file, expectedHeader, new ArrayList<>());
            return rows;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            final String header = reader.readLine();
            if(!header.equals(expectedHeader)) {
                throw new RuntimeException(String.format(
                        "header should be%n: %s%n but was:%n%s", expectedHeader, header));
            }

            String row;
            while ((row = reader.readLine()) != null) {
                rows.add(row.split(",", -1));
            }
        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        return rows;
    }

    private void writeLines(File file, String header, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(header);
            writer.newLine();
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void save() {
        final List<String> pollLines = new ArrayList<>();
        final List<String> optionLines = new ArrayList<>();
        final List<String> voteLines = new ArrayList<>();

        for(AvailabilityPoll poll : polls.values()) {
            final int pollId = poll.getPollId();

            final PollOption confirmed = poll.getConfirmedOption();
            pollLines.add(String.format("%s,%s,%s,%s,%s,%s",
                    pollId,
                    poll.getTitle(),
                    poll.getTask().getTask_id(),
                    poll.getCreator().getUserId(),
                    poll.isClosed(),
                    confirmed == null ? "" : confirmed.getOptionId()));

            for (PollOption option : poll.getOptions()) {
                optionLines.add(String.format("%s,%s,%s",
                        pollId,
                        option.getOptionId(),
                        option.getDateTime()));
            }

            for (AvailabilityVote vote : poll.getVotes()) {
                voteLines.add(String.format("%s,%s,%s",
                        pollId,
                        vote.getOption().getOptionId(),
                        vote.getUser().getUserId()));
            }
        }

        writeLines(pollsFile, POLLS_HEADER, pollLines);
        writeLines(optionsFile, OPTIONS_HEADER, optionLines);
        writeLines(votesFile, VOTES_HEADER, voteLines);
    }


    private int nextPollId= 1;


    @Override
    public int generatePollId() {
        while (polls.containsKey(nextPollId)) {
            nextPollId++;
        }
        return nextPollId++;
    }

    @Override
    public void save(AvailabilityPoll poll) {
        polls.put(poll.getPollId(), poll);
        save();
    }

    @Override
    public AvailabilityPoll get(int pollId) {
        return polls.get(pollId);
    }

    @Override
    public List<AvailabilityPoll> getAll() {
        return new ArrayList<>(polls.values());
    }
}
