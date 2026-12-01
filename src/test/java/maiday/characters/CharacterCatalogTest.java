package maiday.characters;

import static org.junit.Assert.assertEquals;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import org.junit.Test;

import maiday.records.constellationRecord;
import maiday.records.skillRecord;
import tools.jackson.databind.ObjectMapper;

public class CharacterCatalogTest {
    @Test
    public void characterDetailsSurviveJsonRoundTrip() throws Exception {
        UUID id = UUID.randomUUID();
        character source = new character(
                id,
                "Albedo",
                "Kreideprinz",
                "Geo",
                "Sword",
                "Male",
                "Knights of Favonius",
                5,
                "December 23, 2020",
                "Princeps Cretaceus",
                "September 13",
                "Chief alchemist of the Knights of Favonius.",
                List.of(new skillRecord("Favonius Bladework", "A sword technique.")),
                List.of(new constellationRecord("Flower of Eden", "C1", "Increases damage.", 1)),
                Path.of("data/portraits/albedo.webp"));

        character result = new ObjectMapper().readValue(
                new ObjectMapper().writeValueAsString(source),
                character.class);

        assertEquals(id, result.getId());
        assertEquals(source.getName(), result.getName());
        assertEquals(source.getTitle(), result.getTitle());
        assertEquals(source.getVision(), result.getVision());
        assertEquals(source.getWeapon(), result.getWeapon());
        assertEquals(source.getGender(), result.getGender());
        assertEquals(source.getAffiliation(), result.getAffiliation());
        assertEquals(source.getDesc(), result.getDesc());
        assertEquals(source.getRarity(), result.getRarity());
        assertEquals(source.getRelease(), result.getRelease());
        assertEquals(source.getConstellation(), result.getConstellation());
        assertEquals(source.getBirthday(), result.getBirthday());
        assertEquals(source.getSkills(), result.getSkills());
        assertEquals(source.getConstellations(), result.getConstellations());
    }
}
