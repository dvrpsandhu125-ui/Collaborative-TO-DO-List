package view;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Provides a simplified document listener with a single update method.
 *
 * <p>Delegates all document change events to the update method,
 * allowing callers to use lambda expressions.
 */
@FunctionalInterface
public interface SimpleDocumentListener extends DocumentListener {
  /**
   * Handles changes to the document.
   */

  void update();

  @Override
  default void insertUpdate(DocumentEvent e) {
    update();
  }

  @Override
  default void removeUpdate(DocumentEvent e) {
    update();
  }

  @Override
  default void changedUpdate(DocumentEvent e) {
    update();
  }
}