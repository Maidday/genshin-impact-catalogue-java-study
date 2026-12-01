package maiday.commands;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;

public abstract class listCommand {

    public static void list(ArrayList<String> arguments, HashMap<String, String> commandOptions,
            Scanner scanner, Logger logger) throws IOException {
        if (arguments.size() > 1 && !arguments.get(1).equalsIgnoreCase("characters")
                && !arguments.get(1).equalsIgnoreCase("character")
                && !arguments.get(1).equalsIgnoreCase("chars")) {
            throw new IllegalArgumentException("Only characters can be listed in this catalog");
        }

        String id = commandOptions.get("--id");
        if (id == null) {
            id = commandOptions.get("-i");
        }
        if (id == null) {
            for (Map.Entry<UUID, character> entry : Catalog.getInstance().getKnownCharacters().entrySet()) {
                logger.log(entry.getValue().getName() + " UUID: " + entry.getKey());
            }
            return;
        }

        character target = Catalog.getInstance().getKnownCharacters().get(UUID.fromString(id));
        if (target == null) {
            throw new IllegalArgumentException("Unknown character or UUID: " + id);
        }
        logger.log(target.getName() + "\n" + target.getDesc()
                + "\nRarity: " + target.getRarity()
                + "\nID: " + target.getId()
                + "\nSkills:");
        for (var skill : target.getSkills()) {
            logger.log(skill.name() + "\n" + skill.description());
        }
    }
}
