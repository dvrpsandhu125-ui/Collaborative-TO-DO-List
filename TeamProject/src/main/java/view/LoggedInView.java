package view;

import interface_adapters.logged_in.ChangePasswordController;
import interface_adapters.logged_in.LoggedInState;
import interface_adapters.logged_in.LoggedInViewModel;
import interface_adapters.logged_in.LoggedInViewModelListener;
import interface_adapters.logout.LogoutController;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Provides the interface for a logged-in user.
 *
 * <p>Displays the current username and allows the user to change
 * their password or log out of the application.
 */
public class LoggedInView extends JPanel implements ActionListener, LoggedInViewModelListener {

  private final LoggedInViewModel loggedInViewModel;
  private final JLabel passwordErrorField = new JLabel();
  private ChangePasswordController changePasswordController = null;
  private LogoutController logoutController;

  private final JLabel username;

  private final JButton logOut;

  private final JTextField passwordInputField = new JTextField(15);
  private final JButton changePassword;

  /**
   * Constructs the logged-in view and initializes its components.
   *
   * @param loggedInViewModel the view model responsible for managing logged-in state
   */
  public LoggedInView(LoggedInViewModel loggedInViewModel) {
    this.loggedInViewModel = loggedInViewModel;
    this.loggedInViewModel.addListener(this);

    final JLabel title = new JLabel("Logged In");
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    final LabelTextPanel passwordInfo = new LabelTextPanel(
        new JLabel("Password"), passwordInputField);

    final JLabel usernameInfo = new JLabel("Currently logged in: ");
    username = new JLabel();

    final JPanel buttons = new JPanel();
    logOut = new JButton("Log Out");
    buttons.add(logOut);

    changePassword = new JButton("Change Password");
    buttons.add(changePassword);

    logOut.addActionListener(this);

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    passwordInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final LoggedInState currentState = loggedInViewModel.getState();
        currentState.setPassword(passwordInputField.getText());
        loggedInViewModel.setState(currentState);
      }

      @Override
      public void insertUpdate(DocumentEvent e) {
        documentListenerHelper();
      }

      @Override
      public void removeUpdate(DocumentEvent e) {
        documentListenerHelper();
      }

      @Override
      public void changedUpdate(DocumentEvent e) {
        documentListenerHelper();
      }
    });

    changePassword.addActionListener(
        // This creates an anonymous subclass of ActionListener and instantiates it.
        evt -> {
          if (evt.getSource().equals(changePassword)) {
            final LoggedInState currentState = loggedInViewModel.getState();

            this.changePasswordController.execute(
                currentState.getUsername(),
                currentState.getPassword()
            );
          }
        }
    );

    this.add(title);
    this.add(usernameInfo);
    this.add(username);

    this.add(passwordInfo);
    this.add(passwordErrorField);
    this.add(buttons);
  }

  /**
   * React to a button click that results in evt.
   *
   * @param evt the ActionEvent to react to
   */
  public void actionPerformed(ActionEvent evt) {
    if (evt.getSource().equals(logOut)) {
      logoutController.execute();
    }
  }

  public void setChangePasswordController(ChangePasswordController changePasswordController) {
    this.changePasswordController = changePasswordController;
  }

  public void setLogoutController(LogoutController logoutController) {
    this.logoutController = logoutController;
  }

  /**
   * The logged-in state was updated.
   */
  @Override
  public void stateChanged() {
    LoggedInState state = loggedInViewModel.getState();
    username.setText(state.getUsername());
  }

  /**
   * A password change attempt occurred.
   */
  @Override
  public void passwordChanged() {
    LoggedInState state = loggedInViewModel.getState();
    if (state.getPasswordError() == null) {
      JOptionPane.showMessageDialog(this, "password updated for " + state.getUsername());
      passwordInputField.setText("");
    } else {
      JOptionPane.showMessageDialog(this, state.getPasswordError());
    }
  }
}