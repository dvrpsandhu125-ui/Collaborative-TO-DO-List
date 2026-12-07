package view;

import interface_adapters.signup.SignupController;
import interface_adapters.signup.SignupState;
import interface_adapters.signup.SignupViewModel;

import interface_adapters.signup.SignupViewModelListener;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The View for the Signup Use Case.
 */
public class SignupView extends JPanel implements ActionListener, SignupViewModelListener {

    private final SignupViewModel signupViewModel;
    private final JTextField usernameInputField = new JTextField(15);
    private final JPasswordField passwordInputField = new JPasswordField(15);
    private final JPasswordField repeatPasswordInputField = new JPasswordField(15);
    private SignupController signupController = null;

    private final JButton signUp;
    // private final JButton cancel;
    private final JButton toLogin;

    public SignupView(SignupViewModel signupViewModel) {
        this.signupViewModel = signupViewModel;
        signupViewModel.addListener(this);

        final JLabel title = new JLabel(SignupViewModel.TITLE_LABEL);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 26f));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        /*
        final LabelTextPanel usernameInfo = new LabelTextPanel(
                new JLabel(SignupViewModel.USERNAME_LABEL), usernameInputField);
        final LabelTextPanel passwordInfo = new LabelTextPanel(
                new JLabel(SignupViewModel.PASSWORD_LABEL), passwordInputField);
        final LabelTextPanel repeatPasswordInfo = new LabelTextPanel(
                new JLabel(SignupViewModel.REPEAT_PASSWORD_LABEL), repeatPasswordInputField);
         */

        final JPanel form = new JPanel(new GridBagLayout());
        addFormRow(form, 0, SignupViewModel.USERNAME_LABEL, usernameInputField);
        addFormRow(form, 1, SignupViewModel.PASSWORD_LABEL, passwordInputField);
        addFormRow(form, 2, SignupViewModel.REPEAT_PASSWORD_LABEL, repeatPasswordInputField);

        toLogin = new JButton(SignupViewModel.TO_LOGIN_BUTTON_LABEL);
        signUp = new JButton(SignupViewModel.SIGNUP_BUTTON_LABEL);
        matchButtonSizes(toLogin, signUp);

        final JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        buttons.add(toLogin);
        buttons.add(signUp);
        buttons.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttons.setMaximumSize(buttons.getPreferredSize());
        //toLogin = new JButton(SignupViewModel.TO_LOGIN_BUTTON_LABEL);
        //buttons.add(toLogin);
       // signUp = new JButton(SignupViewModel.SIGNUP_BUTTON_LABEL);
        //buttons.add(signUp);
        //cancel = new JButton(SignupViewModel.CANCEL_BUTTON_LABEL);
        //buttons.add(cancel);

        signUp.addActionListener(
                // This creates an anonymous subclass of ActionListener and instantiates it.
                new ActionListener() {
                    public void actionPerformed(ActionEvent evt) {
                        if (evt.getSource().equals(signUp)) {
                            final SignupState currentState = signupViewModel.getState();

                            signupController.execute(
                                    currentState.getUsername(),
                                    currentState.getPassword(),
                                    currentState.getRepeatPassword()
                            );
                        }
                    }
                }
        );

        toLogin.addActionListener(
                new ActionListener() {
                    public void actionPerformed(ActionEvent evt) {
                        signupController.switchToLoginView();
                    }
                }
        );

        //cancel.addActionListener(this);

        addUsernameListener();
        addPasswordListener();
        addRepeatPasswordListener();

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        /*
        this.add(title);
        this.add(usernameInfo);
        this.add(passwordInfo);
        this.add(repeatPasswordInfo);
        this.add(buttons);
         */
        this.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(Box.createVerticalStrut(30));
        this.add(form);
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
        for (JButton b: buttons) {
            b.setPreferredSize(size);
        }
    }

    private void addUsernameListener() {
        usernameInputField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setUsername(usernameInputField.getText());
                signupViewModel.setState(currentState);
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
    }

    private void addPasswordListener() {
        passwordInputField.getDocument().addDocumentListener(new DocumentListener() {

            private void documentListenerHelper() {
                final SignupState currentState = signupViewModel.getState();
                currentState.setPassword(new String(passwordInputField.getPassword()));
                signupViewModel.setState(currentState);
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                documentListenerHelper();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                documentListenerHelper();
            }
          }
        }
    );

    toLogin.addActionListener(
        new ActionListener() {
          public void actionPerformed(ActionEvent evt) {
            signupController.switchToLoginView();
          }
        }
    );

    cancel.addActionListener(this);

    addUsernameListener();
    addPasswordListener();
    addRepeatPasswordListener();

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    this.add(title);
    this.add(usernameInfo);
    this.add(passwordInfo);
    this.add(repeatPasswordInfo);
    this.add(buttons);
  }

  private void addUsernameListener() {
    usernameInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final SignupState currentState = signupViewModel.getState();
        currentState.setUsername(usernameInputField.getText());
        signupViewModel.setState(currentState);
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
  }

  private void addPasswordListener() {
    passwordInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final SignupState currentState = signupViewModel.getState();
        currentState.setPassword(new String(passwordInputField.getPassword()));
        signupViewModel.setState(currentState);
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
  }

  private void addRepeatPasswordListener() {
    repeatPasswordInputField.getDocument().addDocumentListener(new DocumentListener() {

      private void documentListenerHelper() {
        final SignupState currentState = signupViewModel.getState();
        currentState.setRepeatPassword(new String(repeatPasswordInputField.getPassword()));
        signupViewModel.setState(currentState);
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
  }

  @Override
  public void actionPerformed(ActionEvent evt) {
    JOptionPane.showMessageDialog(this, "Cancel not implemented yet.");
  }

  @Override
  public void stateChanged() {
    if (signupViewModel.getState().getUsernameError() != null) {
      JOptionPane.showMessageDialog(this, signupViewModel.getState().getUsernameError());
    }
  }

  public void setSignupController(SignupController controller) {
    this.signupController = controller;
  }
}