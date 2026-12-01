package maiday.records;

import java.nio.file.Path;
import java.util.ArrayList;

// Data Transfer Object for character data received from the web API.
public record charRecord(
        String name,
        String title,
        String vision,
        String weapon,
        String gender,
        String affiliation,
        int rarity,
        String release,
        String constellation,
        String birthday,
        String description,
        ArrayList<skillRecord> skillTalents,
        ArrayList<constellationRecord> constellations,
        Path portrait) {
}
