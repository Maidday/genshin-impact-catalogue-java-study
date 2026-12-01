package maiday.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import maiday.catalog.Catalog;
import maiday.infra.Logger;
import maiday.infra.DataInfrastructure.reader;

public abstract class loadCommand {
    public static void load(ArrayList<String> arguments, HashMap<String, String> commandOptions,
            Logger logger) throws IOException {
        if (arguments.size() > 1 && !arguments.get(1).equalsIgnoreCase("character")
                && !arguments.get(1).equalsIgnoreCase("characters")
                && !arguments.get(1).equalsIgnoreCase("char")) {
            throw new IllegalArgumentException("Only characters can be loaded");
        }

        ArrayList<Path> targets = new ArrayList<>();
        for (Map.Entry<String, String> option : commandOptions.entrySet()) {
            switch (option.getKey().toLowerCase()) {
                case "-f":
                case "--file":
                    targets.add(Path.of(option.getValue()));
                    break;
                case "-d":
                case "--dir":
                case "--directory":
                    try (Stream<Path> files = Files.walk(Path.of(option.getValue()))) {
                        files.filter(Files::isRegularFile)
                                .filter(file -> file.toString().endsWith(".json"))
                                .forEach(targets::add);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown option: " + option.getKey());
            }
        }

        if (targets.isEmpty()) {
            throw new IllegalArgumentException("Specify a character file or directory with --file or --dir");
        }
        for (Path target : targets) {
            Catalog.getInstance().addCharacter(reader.get_instance().readCharacter(target));
        }
    }
}
