package maiday.catalog;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.UUID;
import java.util.stream.Stream;

import maiday.characters.character;
import maiday.infra.DataInfrastructure.reader;

public class Catalog {
    private final HashMap<UUID, character> knownCharacters = new HashMap<>();

    private Catalog() {
        Path path = Path.of("data/characters");
        if (Files.exists(path)) {
            try (Stream<Path> files = Files.walk(path)) {
                files.filter(Files::isRegularFile)
                        .filter(file -> file.toString().endsWith(".json"))
                        .forEach(file -> addCharacter(reader.get_instance().readCharacter(file)));
            } catch (IOException e) {
                throw new UncheckedIOException("Unable to load saved characters", e);
            }
        }
    }

    private static final Catalog INSTANCE = new Catalog();

    public static Catalog getInstance() {
        return INSTANCE;
    }

    public HashMap<UUID, character> getKnownCharacters() {
        return knownCharacters;
    }

    public void addCharacter(character character) {
        knownCharacters.put(character.getId(), character);
    }

    public void removeCharacter(UUID characterId) {
        knownCharacters.remove(characterId);
    }
}
