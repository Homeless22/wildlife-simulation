package main.java.model;

import main.java.config.CreatureProperties;
import main.java.config.IslandConfig;
import main.java.creatures.CreatureFactory;
import main.java.enums.CreatureType;
import main.java.move.RandomDirectionMovement;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class Island {
    Location[][] locations;

    public Island(IslandConfig config) {
        locations = new Location[config.getWidth()][config.getHeight()];
        for (int i = 0; i < config.getWidth(); i++) {
            for (int j = 0; j < config.getHeight(); j++) {
                locations[i][j] = new Location(this, new Position(i, j));
            }
        }
    }

    public boolean isValidPosition(Position position) {
        return (position != null && position.getX() >= 0 && position.getX() < locations.length && position.getY() >= 0 && position.getY() < locations[position.getX()].length);
    }

    public void clearAllLocations() {
        getAllLocationsAsList().forEach(Location::removeAllCreatures);
    }

    public Location getLocation(Position position) {
        return locations[position.getX()][position.getY()];
    }

    public void setLocations(int x, int y, Location location) {
        locations[x][y] = location;
    }

    /**
     * Метод возвращает расположения как список
     *
     * @return
     */
    public List<Location> getAllLocationsAsList() {
        return Arrays.stream(locations)
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());
    }

    /**
     * Заселяем остров существами
     *
     * @param creaturePropertiesMap
     */
    public void populateWithAnimals(Map<CreatureType, CreatureProperties> creaturePropertiesMap) {
        clearAllLocations();
        creaturePropertiesMap.keySet()
                .forEach(creatureType -> {
                    int rows = locations.length;
                    int cols = locations[0].length;
                    int initialCount = creaturePropertiesMap.get(creatureType).getInitialCount();
                    int maxCapacity = creaturePropertiesMap.get(creatureType).getMaxCapacity();
                    int remaindAnimals = Math.min(initialCount, maxCapacity * rows * cols);
                    //Повторно генерим существо для локаций, если осталось нераспределенные существа этого типа
                    while (remaindAnimals > 0) {
                        int i = ThreadLocalRandom.current().nextInt(0, rows - 1);
                        int j = ThreadLocalRandom.current().nextInt(0, cols - 1);
                                //Для каждой локации острова генерим случайное число для существа
                                int locationCreationCount = locations[i][j].getCreatureCountByType(creatureType);
                                if (locationCreationCount < maxCapacity) {
                                    int randomCreatureCount = Math.min(Math.min(ThreadLocalRandom.current().nextInt(0, maxCapacity), remaindAnimals), maxCapacity - locationCreationCount);
                                    locations[i][j].addCreatures(CreatureFactory.newCreatures(creatureType, creaturePropertiesMap.get(creatureType), new RandomDirectionMovement(), randomCreatureCount));
                                    remaindAnimals -= randomCreatureCount;
                                }
                    }
                });
    }

    @Override
    public String toString() {
        StringBuilder value = new StringBuilder();
        for (int i = 0; i < locations.length; i++) {
            for (int j = 0; j < locations[i].length; j++) {
                value.append("[" + i + "]" + "[" + j + "]" + locations[i][j].toString() + "\n");
            }
        }
        return "Island: {" + "locations: " + value.toString() + '}';
    }
}
