package maiday;

import maiday.GUI.MainMenu;
import maiday.GUI.PortraitDownloadProgressWindow;
import maiday.infra.Logger;
import maiday.infra.WebAPI.pull;

public class Main {
    public static void main(String[] args) {
        Logger logger = new Logger("logs/logfile.txt");
        PortraitDownloadProgressWindow progressWindow = new PortraitDownloadProgressWindow();

        try{
            try {
                pull.populate(logger, progressWindow);
            } finally {
                progressWindow.close();
            }
            MainMenu menu = new MainMenu(logger);
        }
        catch(Throwable e){
            
            e.printStackTrace();
        }

        
        
    }
}
