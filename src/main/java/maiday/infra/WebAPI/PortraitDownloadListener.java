package maiday.infra.WebAPI;

public interface PortraitDownloadListener {
    void onPortraitDownloadStarted(String characterName);

    void onPortraitDownloadFinished();
}
