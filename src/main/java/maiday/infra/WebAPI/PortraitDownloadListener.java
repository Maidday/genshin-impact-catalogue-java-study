package maiday.infra.WebAPI;

public interface PortraitDownloadListener {
    void onPortraitDownloadStarted(String characterName);

    default void onPortraitDownloadProgress(long downloadedBytes, long totalBytes) {
    }

    void onPortraitDownloadFinished();
}
