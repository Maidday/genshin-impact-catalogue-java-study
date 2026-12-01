package maiday.GUI;

import java.awt.BorderLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;

import maiday.infra.WebAPI.PortraitDownloadListener;

public class PortraitDownloadProgressWindow implements PortraitDownloadListener {
    private JFrame frame;
    private JLabel message;

    @Override
    public void onPortraitDownloadStarted(String characterName) {
        SwingUtilities.invokeLater(() -> {
            if (frame == null) {
                createWindow();
            }
            message.setText("Downloading portrait for " + characterName + "...");
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    @Override
    public void onPortraitDownloadFinished() {
        SwingUtilities.invokeLater(() -> {
            if (frame != null) {
                frame.setVisible(false);
            }
        });
    }

    public void close() {
        SwingUtilities.invokeLater(() -> {
            if (frame != null) {
                frame.dispose();
                frame = null;
                message = null;
            }
        });
    }

    private void createWindow() {
        frame = new JFrame("Portrait download");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setLayout(new BorderLayout(0, 12));
        frame.getRootPane().setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        message = new JLabel();
        frame.add(message, BorderLayout.NORTH);

        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setStringPainted(true);
        progressBar.setString("Downloading...");
        frame.add(progressBar, BorderLayout.CENTER);

        frame.pack();
    }
}
