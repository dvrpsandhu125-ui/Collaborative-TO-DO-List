package org.example;

import javax.swing.SwingUtilities;

/**
 * Provides the entry point for the application.
 */
public class App {
  /**
   * Launches the application on the Swing event dispatch thread.
   *
   * @param args the command-line arguments
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      AppBuilder appBuilder = new AppBuilder();
      appBuilder.build();
    });
  }
}