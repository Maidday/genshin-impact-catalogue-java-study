package maiday.GUI;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import maiday.characters.character;
import maiday.infra.Logger;
import maiday.infra.DataInfrastructure.writer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CharCard extends JFrame{

    private character _chara;

    public CharCard(character chara, Logger logger) throws IOException{
        super(chara.getName());
        this._chara = chara;
        this.setMinimumSize(new Dimension(400, 600));
        JComponent content = (JComponent) this.getContentPane();
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));
        

        this.initializeContent(logger);

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        this.pack();
        
    }

    public character getChara(){
        return this._chara;
    }

    

    private void initializeContent(Logger logger) throws IOException{
        var content = this.getContentPane();

        for (Field f : this._chara.getClass().getDeclaredFields()){
            try{
                if(!f.getType().equals(Path.class) && !f.getType().equals(List.class)){
                
                    f.setAccessible(true);
                    character target = this._chara;
                    JLabel label = new JLabel(f.getName() + ": " + String.valueOf(f.get(target)));
                    label.setAlignmentX(Component.LEFT_ALIGNMENT);
                    content.add(label);
                
                
                }
                else if(Iterable.class.isAssignableFrom(f.getType())){
                    f.setAccessible(true);
                    Iterable<?> iterable = (Iterable<?>) f.get(this._chara);

                    if(iterable != null){
                        for (Object item : iterable){
                            if (item instanceof Record record){
                                for(Field ff : record.getClass().getDeclaredFields()){
                                    ff.setAccessible(true);
                                    JTextArea JT = new JTextArea(ff.getName()+": "+ff.get(record));
                                    JT.setLineWrap(true);
                                    JT.setWrapStyleWord(true);
                                    JT.setEditable(false);
                                    JT.setOpaque(false);
                                    JT.setAlignmentX(Component.LEFT_ALIGNMENT);
                                    content.add(JT);
                                }
                            }
                        }
                    }
                }
            }
            catch(IllegalAccessException e){
                e.printStackTrace();
            }
            
        }

        addPortrait(content);

        
            JButton download = new JButton("Download");
            download.addActionListener(e  -> {
                try{
                    writer.get_instance().write(_chara, logger);
                }
                catch(IOException ex){
                    ex.printStackTrace();
                }
        } );
        content.add(download);
        
        
    }

    private void addPortrait(java.awt.Container content) {
        Path portrait = this._chara.getPortrait();
        if (portrait == null) {
            portrait = Path.of("data", "images",
                    this._chara.getName().toLowerCase().replace(" ", "-") + ".webp");
        }

        if (!Files.isRegularFile(portrait)) {
            portrait = Path.of("data", "images",
                    this._chara.getName().toLowerCase() + ".webp");
        }

        if (!Files.isRegularFile(portrait)) {
            return;
        }

        try {
            BufferedImage image = ImageIO.read(portrait.toFile());
            if (image == null) {
                throw new IOException("No ImageIO reader could decode " + portrait);
            }

            int maxWidth = 360;
            int maxHeight = 520;
            double scale = Math.min((double) maxWidth / image.getWidth(),
                    (double) maxHeight / image.getHeight());
            int width = Math.max(1, (int) Math.round(image.getWidth() * scale));
            int height = Math.max(1, (int) Math.round(image.getHeight() * scale));
            Image scaled = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);

            JLabel imageLabel = new JLabel(new ImageIcon(scaled));
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            content.add(imageLabel);
        } catch (IOException e) {
            System.err.println("Unable to display portrait " + portrait + ": " + e);
        }
    }
    
    


    
}
