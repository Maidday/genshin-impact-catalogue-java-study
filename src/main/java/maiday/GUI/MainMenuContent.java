package maiday.GUI;
import java.io.IOException;
import java.util.UUID;
import java.util.Map.Entry;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;

public class MainMenuContent extends JPanel{
    public MainMenuContent(Logger logger){
        super();
        

        for(Entry<UUID, character> entry : Catalog.getInstance().getKnownCharacters().entrySet()){
            character target = entry.getValue();
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            JButton button = new JButton(target.getName());
            button.addActionListener(e ->{
                try{
                    wrapCharCard w = new wrapCharCard(new CharCard(target, logger));
                }
                catch(IOException ex){
                    ex.printStackTrace();
                }
            });

            this.add(button);

        }
    }
}
