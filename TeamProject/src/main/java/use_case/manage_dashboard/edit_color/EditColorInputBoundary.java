package use_case.manage_dashboard.edit_color;

/**
 * Defines the input boundary for the Edit Color use case.
 */
public interface EditColorInputBoundary {

  /**
   * Execute the Edit Color Use Case.
   *
   * @param editColorInputData the input data for this use case.
   */
  void execute(EditColorInputData editColorInputData);
}
