package maiday.infra.DataInfrastructure;

import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.*;

import maiday.characters.character;
import maiday.infra.Logger;

// Singleton pattern: shares the JSON writer used by the persistence layer.
public class writer {
    

    private final ObjectMapper objectMapper;
    private static final Path characterDirectory = Path.of("data/characters");
    private writer(){
        this.objectMapper = new ObjectMapper();
        
    }

    private static final writer INSTANCE = new writer();

    public static writer get_instance(){return  INSTANCE;}

    public void write(character character, Logger logger) throws IOException{
        Files.createDirectories(characterDirectory);
        Path file = characterDirectory.resolve(character.getName()+".json");
        objectMapper.writeValue(file.toFile(), character);
        logger.log("Writing to: " + file.toAbsolutePath());

    }
}
