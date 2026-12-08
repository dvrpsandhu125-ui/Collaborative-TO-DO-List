package data_access;

import entity.AvailabilityPoll;
import entity.AvailabilityVote;
import entity.PollOption;
import entity.Task;
import entity.User;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides CSV-based persistence for availability polls.
 *
 * <p>Stores polls, date and time options, and votes in separate CSV files.
 * Reconstructs poll objects using stored task and user IDs.
 */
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
   * Initializes the poll data access object and loads existing poll records.
   *
   * @param pollsPath the path to the polls CSV file
   * @param optionsPath the path to the poll options CSV file
   * @param votesPath the path to the votes CSV file
   * @param userDataAccessObject the data access object used to retrieve users
   * @param taskDataAccessObject the data access object used to retrieve tasks
   * @throws RuntimeException if an error occurs while accessing the files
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
    for (String[] col : readRows(optionsFile, OPTIONS_HEADER)) {
      final int pollId = Integer.parseInt(col[0]);
      final int optionId = Integer.parseInt(col[1]);
      final PollOption option = new PollOption(optionId, LocalDateTime.parse(col[2]));

      AvailabilityPoll poll = polls.get(pollId);

      if (poll != null) {
        poll.addOption(option);
        optionsByKey.put(pollId + ":" + optionId, option);
      }
    }

    for (String[] col : readRows(votesFile, VOTES_HEADER)) {
      final int pollId = Integer.parseInt(col[0]);
      final PollOption option = optionsByKey.get(col[0] + ":" + col[1]);
      final User voter = userDataAccessObject.get(col[2]);

      if (polls.containsKey(pollId) && option != null && voter != null) {
        polls.get(pollId).submitVote(voter, option);
      }
    }

    for (AvailabilityPoll poll : polls.values()) {
      final Integer confirmedId = confirmedById.get(poll.getPollId());
      if (confirmedId != null) {
        poll.confirmOption(poll.getCreator(),
            optionsByKey.get(poll.getPollId() + ":" + confirmedId));
      } else if (closedById.get(poll.getPollId())) {
        poll.closePoll(poll.getCreator());
      }
    }

  }

  /**
   * Reads data rows from a CSV file and validates its header.
   *
   * <p>Initializes the file with the expected header if it is empty
   * or does not exist.
   *
   * @param file the CSV file to read
   * @param expectedHeader the expected header of the CSV file
   * @return a list of rows represented as arrays of strings
   * @throws RuntimeException if the header is invalid or reading fails
   */
  private List<String[]> readRows(File file, String expectedHeader) {
    final List<String[]> rows = new ArrayList<>();

    if (file.length() == 0) {
      writeLines(file, expectedHeader, new ArrayList<>());
      return rows;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
      final String header = reader.readLine();
      if (!header.equals(expectedHeader)) {
        throw new RuntimeException(String.format(
            "header should be%n: %s%n but was:%n%s", expectedHeader, header));
      }

      String row;
      while ((row = reader.readLine()) != null) {
        rows.add(row.split(",", -1));
      }
    } catch (IOException ex) {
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

    for (AvailabilityPoll poll : polls.values()) {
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

  /**
   * Saves an availability poll to memory and persists the poll records.
   *
   * @param poll the availability poll to save
   * @throws RuntimeException if persistence fails
   */
  @Override
  public void save(AvailabilityPoll poll) {
    polls.put(poll.getPollId(), poll);
    save();
  }

  private int nextPollId = 1;

  /**
   * Generates an unused identifier for a new availability poll.
   *
   * @return the generated poll identifier
   */
  @Override
  public int generatePollId() {
    while (polls.containsKey(nextPollId)) {
      nextPollId++;
    }
    return nextPollId++;
  }

  /**
   * Retrieves an availability poll by its identifier.
   *
   * @param pollId the unique identifier of the poll
   * @return the availability poll, or null if it does not exist
   */
  @Override
  public AvailabilityPoll get(int pollId) {
    return polls.get(pollId);
  }

  /**
   * Retrieves all stored availability polls.
   *
   * @return a list containing all availability polls
   */
  @Override
  public List<AvailabilityPoll> getAll() {
    return new ArrayList<>(polls.values());
  }
}
