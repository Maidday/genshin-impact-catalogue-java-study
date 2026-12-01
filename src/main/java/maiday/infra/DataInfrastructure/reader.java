package maiday.infra.DataInfrastructure;

import java.nio.file.Path;

import maiday.characters.character;

import tools.jackson.databind.ObjectMapper;

// Singleton pattern: shares the JSON reader used by the persistence layer.
public class reader {
    private final ObjectMapper objectMapper;

    private reader(){
        objectMapper = new ObjectMapper();
    }

    private static final reader INSTANCE = new reader();

    public static reader get_instance(){return  INSTANCE;}

    public character readCharacter(Path file){
        return objectMapper.readValue(file.toFile(), character.class);
    }
}
