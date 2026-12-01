package maiday.infra.WebAPI;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Objects;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;
import maiday.records.charRecord;
import maiday.records.constellationRecord;
import maiday.records.skillRecord;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public abstract class pull {
    private static final PortraitDownloadListener NO_PROGRESS = new PortraitDownloadListener() {
        @Override
        public void onPortraitDownloadStarted(String characterName) {
        }

        @Override
        public void onPortraitDownloadFinished() {
        }
    };

    public static character pullCharacter(String name, Logger logger) {
        return pullCharacter(name, logger, NO_PROGRESS);
    }

    public static character pullCharacter(String name, Logger logger, PortraitDownloadListener progressListener) {
        Objects.requireNonNull(progressListener, "progressListener");
        try {
            HttpClient httpClient = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    //.uri(new URI("https://genshin.jmp.blue/characters/" + name.toLowerCase().replace(" ", "-")))
                    .uri(new URI("http://127.0.0.1:5000/characters/" + name.toLowerCase().replace(" ", "-"))) // as of 11/28/2026, genshin.jmp.blue has been down for at least a week. I decided to host api locally until it is back up.
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                logger.log("HTTP response code: " + response.statusCode());
                throw new IllegalStateException("HTTP response code: " + response.statusCode());
            }

            Path portrait;

            Path portraitPath = Path.of("data", "images",
                    name.toLowerCase().replace(" ", "-") + ".webp");
            Files.createDirectories(portraitPath.getParent());
            if(!portraitPath.toFile().exists()){
            HttpRequest portraitRequest = HttpRequest.newBuilder()
                    //.uri(new URI("https://genshin.jmp.blue/characters/"+ name.toLowerCase().replace(" ", "-") + "/portrait"))
                    .uri(new URI("http://127.0.0.1:5000/characters/"+ name.toLowerCase().replace(" ", "-") + "/portrait"))
                    .header("Accept", "image/webp,*/*")
                    .GET()
                    .build();
            progressListener.onPortraitDownloadStarted(name);
            try {
                HttpResponse<InputStream> portraitResponse = httpClient.send(
                        portraitRequest, HttpResponse.BodyHandlers.ofInputStream());
                if (portraitResponse.statusCode() == 404) {
                    try (InputStream body = portraitResponse.body()) {
                        logger.log("No portrait found for " + name);
                    }
                    portrait = null;
                } else if (portraitResponse.statusCode() != 200) {
                    try (InputStream body = portraitResponse.body()) {
                        logger.log("HTTP response code: " + portraitResponse.statusCode());
                        throw new IllegalStateException("HTTP response code: " + portraitResponse.statusCode());
                    }
                } else {
                    long totalBytes = portraitResponse.headers().firstValueAsLong("Content-Length").orElse(-1);
                    try (InputStream input = portraitResponse.body();
                            var output = Files.newOutputStream(portraitPath, StandardOpenOption.CREATE,
                                    StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
                        byte[] buffer = new byte[8192];
                        long downloadedBytes = 0;
                        int bytesRead;
                        while ((bytesRead = input.read(buffer)) != -1) {
                            output.write(buffer, 0, bytesRead);
                            downloadedBytes += bytesRead;
                            progressListener.onPortraitDownloadProgress(downloadedBytes, totalBytes);
                        }
                    }
                    portrait = portraitPath;
                }
            } finally {
                progressListener.onPortraitDownloadFinished();
            }
            }
            else{
                portrait = portraitPath;
            }
            JsonNode node = new ObjectMapper().readTree(response.body());
            ArrayList<skillRecord> skills = new ArrayList<>();
            JsonNode skillTalents = node.get("skillTalents");
            for (JsonNode skill : skillTalents) {
                skills.add(new skillRecord(skill.get("name").asString(), skill.get("description").asString()));
            }

            ArrayList<constellationRecord> constellations = new ArrayList<>();
            JsonNode constellationNodes = node.get("constellations");
            for (JsonNode con : constellationNodes){
                constellations.add(new constellationRecord(con.get("name").asString(), con.get("unlock").asString(), con.get("description").asString(), con.get("level").asInt()));
            }

            JsonNode titleNode = node.get("title"); //othervise crashes on travellers(they have no title)
            JsonNode genderNode = node.get("gender");
            charRecord record = new charRecord(
                    node.get("name").asString(),
                    titleNode == null || titleNode.isNull() ? null : titleNode.asString(),
                    node.get("vision").asString(),
                    node.get("weapon").asString(),
                    genderNode == null || genderNode.isNull() ? null : genderNode.asString(),
                    node.get("affiliation").asString(),
                    node.get("rarity").asInt(),
                    node.get("release").asString(),
                    node.get("constellation").asString(),
                    node.get("birthday").asString(),
                    node.get("description").asString(),
                    skills,
                    constellations,
                    portrait);
            character constructed = new character(
                            record.name(),
                            record.title(),
                            record.vision(),
                            record.weapon(),
                            record.gender(),
                            record.affiliation(),
                            record.rarity(),
                            record.release(),
                            record.constellation(),
                            record.birthday(),
                            record.description(),
                            record.skillTalents(),
                            record.constellations(),
                            portrait);
            Catalog.getInstance().addCharacter(constructed);
            return constructed;
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid Genshin data API request URI for character: " + name, e);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to retrieve character data for " + name, e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while retrieving character data for " + name, e);
        }
    }

    public static void populate(Logger logger){
        populate(logger, NO_PROGRESS);
    }

    public static void populate(Logger logger, PortraitDownloadListener progressListener){
        Objects.requireNonNull(progressListener, "progressListener");
        try{
            HttpClient httpClient = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI("http://127.0.0.1:5000/characters"))
                .GET()
                .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                logger.log("HTTP response code: " + response.statusCode());
                throw new IllegalStateException("HTTP response code: " + response.statusCode());
            }
            JsonNode node = new ObjectMapper().readTree(response.body());
            for(JsonNode n: node){
                pullCharacter(n.asString(), logger, progressListener);
            }

        }catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid Genshin data API request URI: " + e);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to retrieve character data " + e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while retrieving character data " + e);
        }


    }
}
