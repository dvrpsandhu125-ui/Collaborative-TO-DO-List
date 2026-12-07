package view;

import interface_adapters.manage_dashboard.EditColorController;
import interface_adapters.manage_dashboard.EditNameController;
import interface_adapters.manage_dashboard.EditPasswordController;

import interface_adapters.manage_dashboard.EditProfileState;
import interface_adapters.manage_dashboard.EditProfileViewModel;

import interface_adapters.manage_dashboard.EditProfileViewModelListener;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The View for the Edit Profile Use Case.
 */
public class EditProfileView extends JPanel implements ActionListener, EditProfileViewModelListener {

    private boolean updatingFields = false;
    private final EditProfileViewModel editProfileViewModel;
    private final JTextField editUsernameInputField = new JTextField(15);
    private final JPasswordField editPasswordInputField = new JPasswordField(15);
    private final JColorChooser editColorChooser = new JColorChooser();

    private final JLabel usernameErrorLabel = new JLabel();
    private final JLabel passwordErrorLabel = new JLabel();
    private final JLabel colorErrorLabel = new JLabel();

    private EditColorController editColorController;
    private EditNameController editNameController;
    private EditPasswordController editPasswordController;

    private final JButton backButton = new JButton("Back");
    private final JButton saveChangesButton = new JButton("Save Changes");
    private final JButton cancelButton = new JButton("Cancel");
    private final JButton undoButton = new JButton("Undo");

    public EditProfileView(EditProfileViewModel editProfileViewModel) {
        this.editProfileViewModel = editProfileViewModel;
        editProfileViewModel.addListener(this);

        backButton.addActionListener(this);
        saveChangesButton.addActionListener(this);
        cancelButton.addActionListener(this);

        final JPanel buttons = new JPanel();
        buttons.add(saveChangesButton);
        buttons.add(cancelButton);
        buttons.add(undoButton);

        final JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.add(backButton);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(new LabelTextPanel(new JLabel("Change name:"), editUsernameInputField));
        this.add(usernameErrorLabel);
        this.add(new LabelTextPanel(new JLabel("Change password:"), editPasswordInputField));
        this.add(passwordErrorLabel);
        this.add(new JLabel("Change color:"));
        this.add(editColorChooser);
        this.add(colorErrorLabel);
        this.add(buttons);

        undoButton.addActionListener(this);

        editUsernameInputField.getDocument().addDocumentListener(
                new DocumentListener() {

                    private void documentListenerHelper() {
                        if (updatingFields) {
                            return;
                        }

                        editProfileViewModel.saveHistory();

                        final EditProfileState state =
                                editProfileViewModel.getState();

                        state.setDraftName(editUsernameInputField.getText());

                        editProfileViewModel.setState(state);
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

        editColorChooser.getSelectionModel().addChangeListener(evt -> {
            if (updatingFields) {
                return;
            }

            final EditProfileState state =
                    editProfileViewModel.getState();

            final String newColor = toHex(editColorChooser.getColor());

            if (!newColor.equalsIgnoreCase(state.getDraftColor())) {
                editProfileViewModel.saveHistory();

                state.setDraftColor(newColor);

                editProfileViewModel.setState(state);
            }
        });
    }

    /**
     * Fills the form with the user's current info. Call this each time the window opens.
     */
    public void loadCurrentProfile() {
        updatingFields = true;
        final EditProfileState state = editProfileViewModel.getState();
        state.setDraftName(state.getName());
        editUsernameInputField.setText(state.getName());
        editPasswordInputField.setText("");
        String savedColor= state.getColor();
        if (!state.getColor().isEmpty()) {
            try{
                if (savedColor.startsWith("#")){
                    editColorChooser.setColor(Color.decode(savedColor));
                } else {
                    Color namedColor = switch (savedColor.toLowerCase()) {
                        case "blue" -> Color.BLUE;
                        case "red" -> Color.RED;
                        case "green" -> Color.GREEN;
                        case "yellow" -> Color.YELLOW;
                        case "pink" -> Color.PINK;
                        case "orange" -> Color.ORANGE;
                        case "black" -> Color.BLACK;
                        case "white" -> Color.WHITE;
                        default -> Color.BLUE;
                    };
                    editColorChooser.setColor(namedColor);
                }
            } catch (IllegalArgumentException e){
                editColorChooser.setColor(Color.BLUE);
            }
        }
        state.setDraftColor(toHex(editColorChooser.getColor()));
        usernameErrorLabel.setText("");
        passwordErrorLabel.setText("");
        colorErrorLabel.setText("");
        editProfileViewModel.clearHistory();
        updatingFields = false;
    }

    private void saveChanges() {
        final EditProfileState state = editProfileViewModel.getState();
        state.setUserIdError("");
        state.setNameError("");
        state.setPasswordError("");
        state.setColorError("");

        final String userId = state.getUserId();
        final String currentName = state.getName();
        final String newName = editUsernameInputField.getText();
        final String newPassword = new String(editPasswordInputField.getPassword());
        final String newColor = toHex(editColorChooser.getColor());

        // Only call use cases for fields that changed. Name goes last,
        // since the other two need the current username.
        if (!newPassword.isEmpty()) {
            editPasswordController.execute(userId, newPassword);
            if (!state.getPasswordError().isEmpty()) {
                return;
            }
        }
        if (!newColor.equalsIgnoreCase(state.getColor())) {
            editColorController.execute(userId, newColor);
            if (!state.getColorError().isEmpty()) {
                return;
            }
        }
        if (!newName.equals(currentName)) {
            editNameController.execute(userId, currentName, newName);
            if (!state.getNameError().isEmpty()) {
                return;
            }
        }

        // The controllers run immediately, so the presenters have already
        // updated the state by now. Close only if everything succeeded.
        if (state.getNameError().isEmpty()
                && state.getPasswordError().isEmpty()
                && state.getColorError().isEmpty()) {
            editProfileViewModel.clearHistory();
            closeWindow();
        }
    }

    private static String toHex(Color c) {
        return String.format("#%02X%02X%02X", c.getRed(), c.getGreen(), c.getBlue());
    }

    private void closeWindow() {
        final Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof JDialog) {
            window.dispose();
        }
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        if (evt.getSource() == saveChangesButton) {
            saveChanges();
        } else if (evt.getSource() == undoButton) {
            editProfileViewModel.undo();
        } else if (evt.getSource() == cancelButton || evt.getSource() == backButton) {
            editProfileViewModel.clearHistory();
            closeWindow();
        }
    }

// Listener methods
    @Override
    public void stateChanged() {
        final EditProfileState state = editProfileViewModel.getState();
        usernameErrorLabel.setText(state.getNameError());
        passwordErrorLabel.setText(state.getPasswordError());
        colorErrorLabel.setText(state.getColorError());
    }

    @Override
    public void usernameChanged() {
        usernameErrorLabel.setText(editProfileViewModel.getState().getNameError());
    }

    @Override
    public void passwordChanged() {
        final String error = editProfileViewModel.getState().getPasswordError();
        passwordErrorLabel.setText(error);
        if (error.isEmpty()) {
            editPasswordInputField.setText("");
        }
    }

    @Override
    public void colorChanged() {
        colorErrorLabel.setText(editProfileViewModel.getState().getColorError());
    }

    //Controllers

    public void setEditNameController(EditNameController controller) {
        this.editNameController = controller;
    }

    public void setEditPasswordController(EditPasswordController controller) {
        this.editPasswordController = controller;
    }

    public void setEditColorController(EditColorController controller) {
        this.editColorController = controller;
    }

    @Override
    public void undoStateChanged() {
        final EditProfileState state = editProfileViewModel.getState();

        updatingFields = true;

        editUsernameInputField.setText(state.getDraftName());

        try {
            editColorChooser.setColor(Color.decode(state.getDraftColor()));
        } catch (IllegalArgumentException e) {
            editColorChooser.setColor(Color.BLUE);
        }

        updatingFields = false;
    }

}
