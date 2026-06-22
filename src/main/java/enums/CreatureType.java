package main.java.enums;

import main.java.creatures.Animal;
import main.java.creatures.Creature;
import main.java.creatures.Plant;
import main.java.creatures.herbivores.*;
import main.java.creatures.predators.*;

import java.util.Arrays;

import static main.java.enums.GroupingStrategy.*;

public enum CreatureType {
    BEAR("bear", Bear.class, "\uD83D\uDC3B", UNIQUE),
    BOA("boa", Boa.class, "\uD83D\uDC0D", UNIQUE),
    EAGLE("eagle", Eagle.class, "\uD83E\uDD85", UNIQUE),
    FOX("fox", Fox.class, "\uD83E\uDD8A", UNIQUE),
    WOLF("wolf", Wolf.class, "\uD83D\uDC3A", UNIQUE),
    BOAR("boar", Boar.class, "\uD83D\uDC17", UNIQUE),
    BUFFALO("buffalo", Buffalo.class, "\uD83D\uDC03", UNIQUE),
    DEER("deer", Deer.class, "\uD83E\uDD8C", UNIQUE),
    DUCK("duck", Duck.class, "\uD83E\uDD86", UNIQUE),
    GOAT("goat", Goat.class, "\uD83D\uDC10", UNIQUE),
    HORSE("horse", Horse.class, "\uD83D\uDC0E", UNIQUE),
    MOUSE("mouse", Mouse.class, "\uD83D\uDC01", UNIQUE),
    RABBIT("rabbit", Rabbit.class, "\uD83D\uDC07", UNIQUE),
    SHEEP("sheep", Sheep.class, "\uD83D\uDC11", UNIQUE),
    CATERPILLAR("caterpillar", Caterpillar.class, "\uD83D\uDC1B", UNIQUE),
    PLANT("plant", Plant.class, "\uD83C\uDF31", AGGREGATE);

    private final String value;
    private final String emoji;
    private final Class<? extends Creature> clazz;
    private final GroupingStrategy groupingStrategy;

    CreatureType(String value, Class<? extends Creature> clazz, String emoji, GroupingStrategy groupingStrategy) {
        this.value = value;
        this.emoji = emoji;
        this.clazz = clazz;
        this.groupingStrategy = groupingStrategy;
    }

    public static CreatureType of(String value) {
        return Arrays.stream(values())
                .filter(unit -> unit.value.equalsIgnoreCase(value))
                .findFirst()
                .orElse(null);
    }

    public static CreatureType of(Class<? extends Creature> clazz) {
        return Arrays.stream(values())
                .filter(unit -> unit.clazz.equals(clazz))
                .findFirst()
                .orElse(null);
    }

    public String getValue() {
        return value;
    }

    public String getEmoji() {
        return emoji;
    }

    public Class<?> getCreatureClass() {
        return this.clazz;
    }

    public GroupingStrategy getGroupingStrategy() {
        return groupingStrategy;
    }

    public boolean isAnimal() {
        return Animal.class.isAssignableFrom(this.clazz);
    }
}
