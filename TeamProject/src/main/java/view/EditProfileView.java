package view;

import interface_adapters.manage_dashboard.EditColorController;
import interface_adapters.manage_dashboard.EditNameController;
import interface_adapters.manage_dashboard.EditPasswordController;
import interface_adapters.manage_dashboard.EditProfileState;
import interface_adapters.manage_dashboard.EditProfileViewModel;
import interface_adapters.manage_dashboard.EditProfileViewModelListener;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * The View for the Edit Profile Use Case.
 */
public class EditProfileView extends JPanel
    implements ActionListener, EditProfileViewModelListener {

  private final EditProfileViewModel editProfileViewModel;
  private final JTextField editUsernameInputField = new JTextField(15);
  private final JPasswordField editPasswordInputField = new JPasswordField(15);
  private final JColorChooser editColorChooser = new JColorChooser(PRESET_COLORS[0]);

  private final JLabel usernameErrorLabel = new JLabel();
  private final JLabel passwordErrorLabel = new JLabel();
  private final JLabel colorErrorLabel = new JLabel();

  private EditColorController editColorController;
  private EditNameController editNameController;
  private EditPasswordController editPasswordController;

  private boolean updatingFields = false;

  private final JButton backButton = new JButton("Back");
  private final JButton saveChangesButton = new JButton("Save Changes");
  private final JButton cancelButton = new JButton("Cancel");
  private final JButton undoButton = new JButton("Undo");

  /**
   * Constructs the edit profile view and initializes its components.
   *
   * @param editProfileViewModel the view model responsible for profile editing state
   */
  public EditProfileView(EditProfileViewModel editProfileViewModel) {
    this.editProfileViewModel = editProfileViewModel;
    editProfileViewModel.addListener(this);

    editColorChooser.setChooserPanels(new AbstractColorChooserPanel[] {
        new PresetPalettePanel()
    });

    backButton.addActionListener(this);
    saveChangesButton.addActionListener(this);
    cancelButton.addActionListener(this);
    undoButton.addActionListener(e -> editProfileViewModel.undo());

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
    this.add(Box.createVerticalStrut(20));
    final JLabel changeColorLabel = new JLabel("Change color:");
    changeColorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    this.add(changeColorLabel);
    this.add(Box.createVerticalStrut(8));
    this.add(editColorChooser);
    this.add(colorErrorLabel);
    this.add(buttons);

    editUsernameInputField.getDocument().addDocumentListener(
        new DocumentListener() {

          private void updateName() {
            if (updatingFields) {
              return;
            }

            editProfileViewModel.saveHistory();

            EditProfileState state = editProfileViewModel.getState();
            state.setDraftName(editUsernameInputField.getText());
            editProfileViewModel.setState(state);
          }

          @Override
          public void insertUpdate(DocumentEvent e) {
            updateName();
          }

          @Override
          public void removeUpdate(DocumentEvent e) {
            updateName();
          }

          @Override
          public void changedUpdate(DocumentEvent e) {
            updateName();
          }
        });

    editColorChooser.getSelectionModel().addChangeListener(e -> {
      if (updatingFields) {
        return;
      }

      editProfileViewModel.saveHistory();

      EditProfileState state = editProfileViewModel.getState();
      state.setDraftColor(toHex(editColorChooser.getColor()));
      editProfileViewModel.setState(state);
    });
  }

  /**
   * Fills the form with the user's current info. Call this each time the window opens.
   */
  public void loadCurrentProfile() {

    updatingFields = true;
    final EditProfileState state = editProfileViewModel.getState();
    editUsernameInputField.setText(state.getName());
    editPasswordInputField.setText("");
    String savedColor = state.getColor();
    if (!state.getColor().isEmpty()) {
      try {
        if (savedColor.startsWith("#")) {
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
      } catch (IllegalArgumentException e) {
        editColorChooser.setColor(Color.BLUE);
      }
    }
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
    } else if (evt.getSource() == cancelButton || evt.getSource() == backButton) {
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

  private static final Color[] PRESET_COLORS = {
      new Color(0x1C2541),
      new Color(0x1b3A5C),
      new Color(0x1F4E79),
      new Color(0x2A4D8F),
      new Color(0x3B3F8C),
      new Color(0x2C5F7C),
      new Color(0x1D5C63),
      new Color(0x21636B),
      new Color(0x1E5245),
      new Color(0x2E5A3A),
      new Color(0x3E4C63),
      new Color(0x2F3640),
      new Color(0x5B3F8C),
      new Color(0x6B3A6E),
      new Color(0x8A2F55),
      new Color(0x7A2E3A),
      new Color(0x7A123A),
      new Color(0x8A3B1F),
      new Color(0x6E4A1E),
  };

  private static final String[] PRESET_NAMES = {
      "Midnight", "Navy", "Ocean", "Cobalt", "Indigo", "Steel Blue",
      "Deep Teal", "Teal", "Pine", "Forest", "Slate", "Charcoal",
      "Violet", "Plum", "Berry", "Wine", "Rust", "Sunset", "Brown",
  };

  // A grid of clickable color squares that replaces the JColorChooser's default tabs.
  private static final class PresetPalettePanel extends AbstractColorChooserPanel {
    private static final int SWATCH_SIZE = 28;
    private final JPanel[] swatches = new JPanel[PRESET_COLORS.length];

    @Override
    protected void buildChooser() {
      setLayout(new GridLayout(3, 6, 6, 6));
      for (int i = 0; i < PRESET_COLORS.length; i++) {
        final Color color = PRESET_COLORS[i];
        final JPanel swatch = new JPanel();
        swatch.setBackground(color);
        swatch.setOpaque(true);
        swatch.setPreferredSize(new Dimension(SWATCH_SIZE, SWATCH_SIZE));
        swatch.setToolTipText(PRESET_NAMES[i]);
        swatch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        swatch.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e) {
            getColorSelectionModel().setSelectedColor(color);
          }
        });
        swatches[i] = swatch;
        add(swatch);
      }
    }

    @Override
    public void updateChooser() {
      final Color selected = getColorFromModel();
      for (int i = 0; i < swatches.length; i++) {
        if (PRESET_COLORS[i].equals(selected)) {
          swatches[i].setBorder(BorderFactory.createCompoundBorder(
              BorderFactory.createLineBorder(Color.BLACK, 2),
              BorderFactory.createLineBorder(Color.WHITE, 2)
          ));
        } else {
          swatches[i].setBorder(BorderFactory.createEmptyBorder());
        }
      }
    }

    @Override
    public String getDisplayName() {
      return "Colors";
    }

    @Override
    public Icon getSmallDisplayIcon() {
      return null;
    }

    @Override
    public Icon getLargeDisplayIcon() {
      return null;
    }
  }

  public void setEditNameController(EditNameController controller) {
    this.editNameController = controller;
  }

  public void setEditPasswordController(EditPasswordController controller) {
    this.editPasswordController = controller;
  }

  public void setEditColorController(EditColorController controller) {
    this.editColorController = controller;
  }

}