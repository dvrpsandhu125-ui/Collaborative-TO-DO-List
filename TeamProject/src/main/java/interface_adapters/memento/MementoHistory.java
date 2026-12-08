package interface_adapters.memento;

import java.util.Stack;

/**
 * Manages the history of saved mementos for undo operations.
 *
 * <p>Stores snapshots in a stack, allowing the most recently saved state
 * to be retrieved and removed first.
 *
 * @param <T> the type of memento stored in the history
 */
public class MementoHistory<T> {

  private final Stack<T> history = new Stack<>();

  /**
   * Saves a memento to the history.
   *
   * @param memento the memento to save
   */
  public void save(T memento) {
    history.push(memento);
  }

  /**
   * Retrieves and removes the most recently saved memento.
   *
   * @return the most recent memento, or null if the history is empty
   */
  public T undo() {
    if (!history.isEmpty()) {
      return history.pop();
    } else {
      return null;
    }
  }

  /**
   * Determines whether an undo operation is available.
   *
   * @return true if the history contains at least one memento
   */
  public boolean canUndo() {
    return !history.isEmpty();
  }

  /**
   * Clears all saved mementos from the history.
   */
  public void clear() {
    history.clear();
  }
}