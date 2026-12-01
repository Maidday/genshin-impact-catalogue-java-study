package maiday.characters;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import maiday.records.constellationRecord;
import maiday.records.skillRecord;

public class character {
    private final UUID id;
    private final String name;
    private final String title;
    private final String vision;
    private final String weapon;
    private final String gender;
    private final String affiliation;
    private final int rarity;
    private final String release;
    private final String constellation;
    private final String birthday;
    private final String desc;
    private final Path portrait;

    private final List<skillRecord> skills;
    private final List<constellationRecord> constellations;

    public character(String name, String desc, int rarity) {
        this(UUID.randomUUID(), name, null, null, null, null, null, rarity, null, null, null, desc, List.of(),
                List.of(), null);
    }

    public character(String name, String title, String vision, String weapon, String gender, String affilation, int rarity, String release, String constellation, String birthday, String description, List<skillRecord> skills, List<constellationRecord> constellations, Path portrait) {
        this(UUID.randomUUID(), name, title, vision, weapon, gender, affilation, rarity, release, constellation, birthday, description, skills, constellations, portrait);
    }

    public character(UUID id, String name, String desc, int rarity, List<skillRecord> skills) {
        this(id, name, null, null, null, null, null, rarity, null, null, null, desc, skills, List.of(), null);
    }

    @JsonCreator
    public character(
            @JsonProperty("id") UUID id,
            @JsonProperty("name") String name,
            @JsonProperty("title") String title,
            @JsonProperty("vision") String vision,
            @JsonProperty("weapon") String weapon,
            @JsonProperty("gender") String gender,
            @JsonProperty("affiliation") String affiliation,
            @JsonProperty("rarity") int rarity,
            @JsonProperty("release") String release,
            @JsonProperty("constellation") String constellation,
            @JsonProperty("birthday") String birthday,
            @JsonProperty("description") String desc,
            @JsonProperty("skills") List<skillRecord> skills,
            @JsonProperty("constellations") List<constellationRecord> constellations,
            @JsonProperty("portrait") Path portrait ){
        this.id = id == null ? UUID.randomUUID() : id;
        this.name = name;
        this.title = title;
        this.vision = vision;
        this.weapon = weapon;
        this.gender = gender;
        this.affiliation = affiliation;
        this.release = release;
        this.constellation = constellation;
        this.birthday = birthday;
        this.desc = desc;
        this.rarity = rarity;
        this.skills = skills == null ? List.of() : List.copyOf(skills);
        this.constellations = constellations == null ? List.of() : List.copyOf(constellations);
        this.portrait = portrait == null? null : portrait;
    }

    public UUID getId() {
        return id;
    }

    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    @JsonProperty("vision")
    public String getVision() {
        return vision;
    }

    @JsonProperty("weapon")
    public String getWeapon() {
        return weapon;
    }

    @JsonProperty("gender")
    public String getGender() {
        return gender;
    }

    @JsonProperty("affiliation")
    public String getAffiliation() {
        return affiliation;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("description")
    public String getDesc() {
        return desc;
    }

    @JsonProperty("rarity")
    public int getRarity() {
        return rarity;
    }

    @JsonProperty("release")
    public String getRelease() {
        return release;
    }

    @JsonProperty("constellation")
    public String getConstellation() {
        return constellation;
    }

    @JsonProperty("birthday")
    public String getBirthday() {
        return birthday;
    }

    @JsonProperty("skills")
    public List<skillRecord> getSkills() {
        return skills;
    }

    @JsonProperty("constellations")
    public List<constellationRecord> getConstellations() {
        return constellations;
    }

    @JsonProperty("portrait")
    public Path getPortrait(){
        return portrait;
    }

    @Override
    public String toString() {
        return name;
    }
}
