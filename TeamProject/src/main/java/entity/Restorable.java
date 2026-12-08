package entity;

/**
 * Defines the behavior of an entity that can be restored after deletion.
 */
public interface Restorable {
  /**
   * Restores the deleted entity.
   */
  void restore();
}