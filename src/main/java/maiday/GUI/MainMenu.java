package maiday.GUI;

import maiday.GUI.MainMenuContent;
import maiday.infra.Logger;

import java.awt.Dimension;

import javax.swing.*;

public class MainMenu extends JFrame{

    public MainMenu(Logger logger){
        super("Genshin Catalog");
        //Add children below
        JComponent content = (JComponent) new MainMenuContent(logger);
        JScrollPane wrapped = new JScrollPane(content);
        this.setMinimumSize(new Dimension(400, 600));
        wrapped.getVerticalScrollBar().setUnitIncrement(16);
        this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
        this.getContentPane().add(wrapped);



        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setVisible(true);
    }
    
}
