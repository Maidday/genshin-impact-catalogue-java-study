package maiday.GUI;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;

public class CharacterCreation extends JFrame {
    private final JTextField nameField = new JTextField(20);
    private final JTextField titleField = new JTextField(20);
    private final JTextField visionField = new JTextField(20);
    private final JTextField weaponField = new JTextField(20);
    private final JTextField genderField = new JTextField(20);
    private final JTextField affiliationField = new JTextField(20);
    private final JTextField rarityField = new JTextField(20);
    private final JTextField releaseField = new JTextField(20);
    private final JTextField constellationField = new JTextField(20);
    private final JTextField birthdayField = new JTextField(20);
    private final JTextArea descriptionField = new JTextArea(4, 20);

    private final Logger logger;
    private final Consumer<character> onCreated;

    public CharacterCreation(Logger logger, Consumer<character> onCreated) {
        super("Character creation menu");
        this.logger = logger;
        this.onCreated = onCreated;

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        addField(form, 0, "Name", nameField);
        addField(form, 1, "Title", titleField);
        addField(form, 2, "Vision", visionField);
        addField(form, 3, "Weapon", weaponField);
        addField(form, 4, "Gender", genderField);
        addField(form, 5, "Affiliation", affiliationField);
        addField(form, 6, "Rarity (1-5)", rarityField);
        addField(form, 7, "Release", releaseField);
        addField(form, 8, "Constellation", constellationField);
        addField(form, 9, "Birthday", birthdayField);

        descriptionField.setLineWrap(true);
        descriptionField.setWrapStyleWord(true);
        addField(form, 10, "Description", new JScrollPane(descriptionField));

        JButton createButton = new JButton("Create character");
        createButton.addActionListener(event -> createCharacter());

        setLayout(new BorderLayout());
        add(new JScrollPane(form), BorderLayout.CENTER);
        JPanel actions = new JPanel();
        actions.add(createButton);
        add(actions, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(420, 540));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addField(JPanel form, int row, String label, java.awt.Component field) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.LINE_START;
        labelConstraints.insets = new Insets(4, 4, 4, 10);
        form.add(new JLabel(label + ":"), labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(4, 4, 4, 4);
        form.add(field, fieldConstraints);
    }

    private void createCharacter() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showValidationError("Enter a character name.");
            nameField.requestFocusInWindow();
            return;
        }

        int rarity;
        try {
            rarity = Integer.parseInt(rarityField.getText().trim());
        } catch (NumberFormatException exception) {
            showValidationError("Rarity must be a whole number from 1 to 5.");
            rarityField.requestFocusInWindow();
            return;
        }
        if (rarity < 1 || rarity > 5) {
            showValidationError("Rarity must be a whole number from 1 to 5.");
            rarityField.requestFocusInWindow();
            return;
        }

        character created = new character(
                name,
                optionalText(titleField),
                optionalText(visionField),
                optionalText(weaponField),
                optionalText(genderField),
                optionalText(affiliationField),
                rarity,
                optionalText(releaseField),
                optionalText(constellationField),
                optionalText(birthdayField),
                optionalText(descriptionField),
                List.of(),
                List.of(),
                null);

        Catalog.getInstance().addCharacter(created);
        onCreated.accept(created);
        dispose();
        try {
            new wrapCharCard(new CharCard(created, logger));
        } catch (java.io.IOException exception) {
            JOptionPane.showMessageDialog(
                    null,
                    "The character was created, but its details could not be opened: "
                            + exception.getMessage(),
                    "Unable to open character",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private String optionalText(JTextComponent field) {
        String value = field.getText().trim();
        return value.isEmpty() ? null : value;
    }

    private void showValidationError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid character details", JOptionPane.ERROR_MESSAGE);
    }
}
