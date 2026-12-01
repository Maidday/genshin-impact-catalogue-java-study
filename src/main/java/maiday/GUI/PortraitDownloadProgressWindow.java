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
    private JProgressBar progressBar;

    @Override
    public void onPortraitDownloadStarted(String characterName) {
        SwingUtilities.invokeLater(() -> {
            if (frame == null) {
                createWindow();
            }
            message.setText("Downloading portrait for " + characterName + "...");
            progressBar.setValue(0);
            progressBar.setIndeterminate(true);
            progressBar.setString("Downloading...");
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

    @Override
    public void onPortraitDownloadProgress(long downloadedBytes, long totalBytes) {
        SwingUtilities.invokeLater(() -> {
            if (progressBar == null) {
                return;
            }

            if (totalBytes > 0) {
                int percentage = (int) Math.min(100, downloadedBytes * 100.0 / totalBytes);
                progressBar.setIndeterminate(false);
                progressBar.setValue(percentage);
                progressBar.setString("Downloading... " + percentage + "%");
            } else {
                progressBar.setIndeterminate(true);
                progressBar.setString("Downloading...");
            }
        });
    }

    public void close() {
        SwingUtilities.invokeLater(() -> {
            if (frame != null) {
                frame.dispose();
                frame = null;
                message = null;
                progressBar = null;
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

        progressBar = new JProgressBar(0, 100);
        progressBar.setIndeterminate(true);
        progressBar.setStringPainted(true);
        progressBar.setString("Downloading...");
        frame.add(progressBar, BorderLayout.CENTER);

        frame.pack();
    }
}
