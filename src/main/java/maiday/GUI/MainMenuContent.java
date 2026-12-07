package maiday.GUI;
import java.io.IOException;
import java.util.UUID;
import java.util.Map.Entry;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;

public class MainMenuContent extends JPanel{
    private final Logger logger;

    public MainMenuContent(Logger logger){
        super();
        this.logger = logger;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JButton createButton = new JButton("Create character");
        createButton.addActionListener(e -> new CharacterCreation(logger, this::addCharacterButton));
        this.add(createButton);
        
        for(Entry<UUID, character> entry : Catalog.getInstance().getKnownCharacters().entrySet()){
            addCharacterButton(entry.getValue());
        }
    }

    private void addCharacterButton(character target) {
        JButton button = new JButton(target.getName());
        button.addActionListener(e -> {
            try {
                new wrapCharCard(new CharCard(target, logger));
            } catch (IOException exception) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unable to open character details: " + exception.getMessage(),
                        "Unable to open character",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        this.add(button);
        this.revalidate();
        this.repaint();
    }
}
