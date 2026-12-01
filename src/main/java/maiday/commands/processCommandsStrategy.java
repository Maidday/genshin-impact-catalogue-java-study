package maiday.commands;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import maiday.infra.Logger;
import maiday.records.parserResult;

public abstract class processCommandsStrategy {
    private processCommandsStrategy() { }

    private static final processCommandsStrategy INSTANCE = new processCommandsStrategy() { };

    public static processCommandsStrategy getInstance() {
        return INSTANCE;
    }

    public void listener(Scanner scanner, Logger logger) throws IOException {
        logger.log("Awaiting for command input now\n");
        System.out.print(">");
        String[] input = scanner.nextLine().split(" ");
        parserResult parsed = parser.parse(input);
        ArrayList<String> arguments = parsed.arguments();
        HashMap<String, String> options = parsed.options();
        logger.log("Args: " + arguments + "\nOptions: " + options);

        switch (arguments.get(0).toLowerCase()) {
            case "create":
                createCommand.create(arguments, options, scanner, logger);
                break;
            case "ls":
                listCommand.list(arguments, options, scanner, logger);
                break;
            case "save":
                saveCommand.save(arguments, options, logger);
                break;
            case "load":
                loadCommand.load(arguments, options, logger);
                break;
            case "pull":
                pullCommand.pull(arguments, options, logger);
                break;
            case "help":
                logger.log("create character --name <name> --desc <description> --rarity <rarity>\n"
                        + "ls [characters] [--id <uuid>]\n"
                        + "save character --target <uuid>\n"
                        + "load character --file <path> | --dir <path>\n"
                        + "pull character --name <name>\n"
                        + "exit - terminates program.");
                break;
            case "exit":
                System.exit(0);
                break;
            default:
                throw new IllegalArgumentException("Unknown character catalog command");
        }
    }
}
