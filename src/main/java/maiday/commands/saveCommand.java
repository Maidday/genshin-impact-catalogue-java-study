package maiday.commands;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;
import maiday.infra.DataInfrastructure.writer;

public abstract class saveCommand {
    public static void save(ArrayList<String> arguments, HashMap<String, String> commandOptions,
            Logger logger) throws IOException {
        if (arguments.size() > 1 && !arguments.get(1).equalsIgnoreCase("character")
                && !arguments.get(1).equalsIgnoreCase("characters")
                && !arguments.get(1).equalsIgnoreCase("char")) {
            throw new IllegalArgumentException("Only characters can be saved");
        }

        String id = commandOptions.get("--target");
        if (id == null) {
            id = commandOptions.get("-t");
        }
        if (id == null) {
            throw new IllegalArgumentException("Specify a character with --target <uuid>");
        }

        character target = Catalog.getInstance().getKnownCharacters().get(UUID.fromString(id));
        if (target == null) {
            throw new IllegalArgumentException("Character not found: " + id);
        }
        writer.get_instance().write(target, logger);
    }
}
