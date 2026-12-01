package maiday.GUI;
import java.awt.Dimension;

import javax.swing.*;

public class wrapCharCard extends JFrame{
    public wrapCharCard(CharCard target){
        super(target.getChara().getName());
        JComponent content = (JComponent) target.getContentPane();
        JScrollPane wrapped = new JScrollPane(content);
        this.setMinimumSize(new Dimension(400, 600));
        wrapped.getVerticalScrollBar().setUnitIncrement(16);
        this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
        this.getContentPane().add(wrapped);

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.setVisible(true);

    }
}
