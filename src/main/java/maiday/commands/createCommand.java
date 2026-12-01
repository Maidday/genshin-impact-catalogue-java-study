package maiday.commands;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import maiday.catalog.Catalog;
import maiday.characters.character;
import maiday.infra.Logger;

public abstract class createCommand {

    public static void create(ArrayList<String> arguments, HashMap<String, String> commandOptions,
            Scanner scanner, Logger logger) throws IOException {
        if (arguments.size() > 1 && !arguments.get(1).equalsIgnoreCase("character")
                && !arguments.get(1).equalsIgnoreCase("char")) {
            throw new IllegalArgumentException("Only characters can be created in this catalog");
        }

        if (commandOptions.containsKey("-h") || commandOptions.containsKey("--help")) {
            logger.log("create character --name <name> --desc <description> --rarity <rarity>");
            return;
        }

        String name = null;
        String description = null;
        Integer rarity = null;
        for (Map.Entry<String, String> option : commandOptions.entrySet()) {
            switch (option.getKey().toLowerCase()) {
                case "-n":
                case "--name":
                    name = option.getValue();
                    break;
                case "-d":
                case "--desc":
                case "--description":
                    description = option.getValue();
                    break;
                case "-r":
                case "--rarity":
                    rarity = Integer.parseInt(option.getValue());
                    break;
                default:
                    throw new IllegalArgumentException("Unknown option: " + option.getKey());
            }
        }

        if (name == null) {
            logger.log("Enter character name:");
            name = scanner.nextLine();
        }
        if (description == null) {
            logger.log("Enter character description:");
            description = scanner.nextLine();
        }
        if (rarity == null) {
            logger.log("Enter character rarity:");
            rarity = Integer.parseInt(scanner.nextLine());
        }

        Catalog.getInstance().addCharacter(new character(name, description, rarity));
    }
}
