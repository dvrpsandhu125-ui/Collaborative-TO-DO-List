package view;

import interface_adapters.ViewManagerModel;
import interface_adapters.login.LoginController;
import interface_adapters.login.LoginState;
import interface_adapters.login.LoginViewModel;
import interface_adapters.login.LoginViewModelListener;
import interface_adapters.signup.SignupViewModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Provides the interface for logging into the application.
 *
 * <p>Allows users to enter their credentials, receive login feedback,
 * and navigate to the signup view.
 */
public class LoginView extends JPanel implements ActionListener, LoginViewModelListener {

  private final LoginViewModel loginViewModel;

  private final JTextField usernameInputField = new JTextField(15);
  private final JLabel loginErrorField = new JLabel();

  private final JPasswordField passwordInputField = new JPasswordField(15);

  private final JButton logIn;
  private LoginController loginController = null;
  private SignupViewModel signupViewModel;
  private ViewManagerModel viewManagerModel;

  /**
   * Constructs the login view and initializes its components.
   *
   * @param loginViewModel the view model responsible for managing login state
   */
  public LoginView(LoginViewModel loginViewModel) {

    this.loginViewModel = loginViewModel;
    this.loginViewModel.addListener(this);

    final JLabel title = new JLabel("Log In");
    title.setFont(title.getFont().deriveFont(Font.BOLD, 26f));
    title.setAlignmentX(Component.CENTER_ALIGNMENT);
    final JPanel form = new JPanel(new GridBagLayout());
    addFormRow(form, 0, "Username", usernameInputField);
    addFormRow(form, 1, "Password", passwordInputField);
    form.setAlignmentX(Component.CENTER_ALIGNMENT);

    loginErrorField.setForeground(new Color(0xB00020));
    loginErrorField.setAlignmentX(Component.CENTER_ALIGNMENT);
    logIn = new JButton("Log in");
    final JButton signupButton = new JButton("Sign Up");
    matchButtonSizes(logIn, signupButton);

    final JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));

    buttons.add(logIn);
    buttons.add(signupButton);
    buttons.setAlignmentX(Component.CENTER_ALIGNMENT);
    buttons.setMaximumSize(buttons.getPreferredSize());


    signupButton.addActionListener(evt -> {
      viewManagerModel.setState(SignupViewModel.VIEW_NAME);
      viewManagerModel.notifyViewChanged();
    });


    logIn.addActionListener(
        new ActionListener() {
          public void actionPerformed(ActionEvent evt) {
            if (evt.getSource().equals(logIn)) {
              final LoginState currentState = loginViewModel.getState();
              loginController.execute(
                  currentState.getUsername(),
                  currentState.getPassword()
              );
            }
          }
        }
    );

    usernameInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final LoginState currentState = loginViewModel.getState();
        currentState.setUsername(usernameInputField.getText());
        loginViewModel.setState(currentState);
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

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    passwordInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final LoginState currentState = loginViewModel.getState();
        currentState.setPassword(new String(passwordInputField.getPassword()));
        loginViewModel.setState(currentState);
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

    this.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
    this.add(Box.createVerticalGlue());
    this.add(title);
    this.add(Box.createVerticalStrut(30));
    this.add(form);
    this.add(Box.createVerticalStrut(6));
    this.add(loginErrorField);
    this.add(Box.createVerticalStrut(20));
    this.add(buttons);
    this.add(Box.createVerticalGlue());

    UIStyle.applyTo(this);
    form.setMaximumSize(form.getPreferredSize());
  }

  private static void addFormRow(JPanel form, int row, String labelText, JComponent field) {
    final GridBagConstraints c = new GridBagConstraints();
    c.gridy = row;
    c.insets = new Insets(8, 8, 8, 8);

    c.gridx = 0;
    c.anchor = GridBagConstraints.EAST;
    form.add(new JLabel(labelText), c);

    c.gridx = 1;
    c.anchor = GridBagConstraints.WEST;
    form.add(field, c);
  }

  private static void matchButtonSizes(JButton... buttons) {
    int width = 0;
    int height = 0;
    for (JButton b : buttons) {
      width = Math.max(width, b.getPreferredSize().width);
      height = Math.max(height, b.getPreferredSize().height);
    }
    final Dimension size = new Dimension(width + 20, height);
    for (JButton b : buttons) {
      b.setPreferredSize(size);
    }
  }

  /**
   * React to a button click that results in evt.
   *
   * @param evt the ActionEvent to react to
   */
  public void actionPerformed(ActionEvent evt) {
    System.out.println("Click " + evt.getActionCommand());
  }

  @Override
  public void stateChanged() {
    setFields(loginViewModel.getState());
    loginErrorField.setText(loginViewModel.getState().getLoginError());
  }

  private void setFields(LoginState state) {
    usernameInputField.setText(state.getUsername());
  }

  public void setLoginController(LoginController loginController) {
    this.loginController = loginController;
  }

  /**
   * Configures navigation from the login view to the signup view.
   *
   * @param signupViewModel the view model for the signup view
   * @param viewManagerModel the model responsible for switching views
   */
  public void setSignupNavigation(SignupViewModel signupViewModel,
                                  ViewManagerModel viewManagerModel) {
    this.signupViewModel = signupViewModel;
    this.viewManagerModel = viewManagerModel;
  }
}