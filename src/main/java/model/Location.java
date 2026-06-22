package main.java.model;

import main.java.creatures.Creature;
import main.java.enums.CreatureType;
import main.java.enums.GroupingStrategy;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static main.java.enums.GroupingStrategy.AGGREGATE;

public class Location {
    private Island island;
    private Position position;
    Map<CreatureType, List<Creature>> creaturesByType = new ConcurrentHashMap<>();

    private Location() {
    }

    public Location(Island island, Position position) {
        this.island = island;
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public void addCreature(Creature creature) {
        if (creature == null) return;
        //
        if (!creaturesByType.containsKey(creature.getCreatureType())) {
            creaturesByType.put(creature.getCreatureType(), new ArrayList<>());
            creature.setCurrentLocation(this);
            creaturesByType.get(creature.getCreatureType()).add(creature);
            return;
        }
        GroupingStrategy strategy = creature.getCreatureType().getGroupingStrategy();
        if (AGGREGATE.equals(strategy)) {
            Creature foundCreature = creaturesByType.get(creature.getCreatureType()).getFirst();
            foundCreature.setWeight(foundCreature.getWeight() + creature.getWeight());
        } else {
            creature.setCurrentLocation(this);
            creaturesByType.get(creature.getCreatureType()).add(creature);
        }
    }

    public void addCreatures(List<? extends Creature> creatures) {
        if (creatures == null || creatures.isEmpty()) {
            return;
        }
        for (Creature creature : creatures) {
            addCreature(creature);
        }

    }

    public void removeCreature(Creature creature) {
        if (creature == null || !creaturesByType.containsKey(creature.getCreatureType())) return;
        creaturesByType.get(creature.getCreatureType()).remove(creature);
        if (creaturesByType.get(creature.getCreatureType()).size() == 0) {
            creaturesByType.remove(creature.getCreatureType());
        }
    }

    public void removeAllCreatures() {
        if (creaturesByType == null || creaturesByType.isEmpty()) {
            return;
        }
        creaturesByType.values().forEach(Collection::clear);
        creaturesByType.clear();
    }

    public void removeCreaturesByType(CreatureType creatureType) {
        if (creaturesByType.containsKey(creatureType)) {
            creaturesByType.get(creatureType).clear();
        }
    }

    public int getCreatureCount() {
        Long count = creaturesByType.values()
                .stream()
                .mapToLong(List::size)
                .sum();
        return count.intValue();
    }

    public int getCreatureCountByType(CreatureType creatureType) {
        if (!creaturesByType.containsKey(creatureType)) {
            return 0;
        }
        return creaturesByType.get(creatureType).size();
    }

    public List<? extends Creature> getCreatures() {
            List<List<Creature>> lists = new ArrayList<>(creaturesByType.values());
            List<Creature> result = new ArrayList<>();
            for (List<Creature> list : lists) {
                // Создаем копию каждого списка
                result.addAll(new ArrayList<>(list));
            }
            return result.stream().filter(Objects::nonNull).collect(Collectors.toList());
/*
        return creaturesByType.values().stream()
                .flatMap(List::stream)
                .toList();
*/
    }

    public List<? extends Creature> getCreaturesByType(CreatureType creatureType) {
        if (!creaturesByType.containsKey(creatureType)) {
            return Collections.emptyList();
        }

        return creaturesByType.get(creatureType);
    }

    /*
        public List<? extends Creature> getCreatures() {
            return creatures;
        }

        public void setCreatures(List<Creature> creatures) {
            this.creatures = creatures;
        }
    */
    /*
    public int getPlants() {
        return plants;
    }

    public void setPlants(Plant p) {
        this.plants = plants;
    }

    public void increasePlants(int n) {
        plant.setWeight(plant.getWeight() + n);
    }

    public void decreasePlants(int n) {
        plants = Math.max(0, plants - n);
    }
*/
    @Override
    public String toString() {
        StringBuilder value = new StringBuilder();
        creaturesByType.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().size()
                ))
                .forEach((type, count) ->
                        value.append(type.getEmoji() + ": " + count + "; "));
        // value.append(CreatureType.of(plant.getClass()).getEmoji() + ": " + plant.getWeight() + "; ");
        return "{" + "creatures=[" + value.toString() + "]}";
    }
}
