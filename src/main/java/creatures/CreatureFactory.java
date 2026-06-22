package main.java.creatures;

import main.java.config.CreatureProperties;
import main.java.enums.CreatureType;
import main.java.move.Movable;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class CreatureFactory {
    private CreatureFactory() {}

    public static Creature newCreature(CreatureType type, CreatureProperties properties, Movable movable) {
        try {
            return (Creature) type.getCreatureClass().getConstructor(CreatureProperties.class, Movable.class).newInstance(properties, movable);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException("Не удалось создать существо типа " + type, e);
        }
    }

    public static List<Creature> newCreatures(CreatureType type, CreatureProperties properties, Movable movable, int count) {
        List<Creature> creatures = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            creatures.add(newCreature(type, properties, movable));
        }
        return creatures;
    }
/*
    public static <T extends Creature> T newCreature(CreatureType type, CreatureProperties properties) {
        try {
            return (T) type.getCreatureClass().getConstructor(CreatureProperties.class).newInstance(properties);
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException("Не удалось создать существо типа " + type, e);
        }
    }

    public static <T extends Creature> List<T> newCreatures(CreatureType type, CreatureProperties properties, int count) {
        List<T> creatures = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            creatures.add(CreatureFactory.newCreature(type, properties));
        }
        return creatures;
    }
 */
}
