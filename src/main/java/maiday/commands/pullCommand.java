package maiday.commands;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import maiday.infra.Logger;
import maiday.infra.WebAPI.pull;

public abstract class pullCommand {
    public static void pull(ArrayList<String> arguments, HashMap<String, String> commandOptions,
            Logger logger) throws IOException {
        if (arguments.size() > 1 && !arguments.get(1).equalsIgnoreCase("character")
                && !arguments.get(1).equalsIgnoreCase("characters")
                && !arguments.get(1).equalsIgnoreCase("char")) {
            throw new IllegalArgumentException("Only characters can be pulled");
        }

        String name = commandOptions.get("--name");
        if (name == null) {
            name = commandOptions.get("-n");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Specify a character name with --name");
        }
        pull.pullCharacter(name, logger);
    }
}
