package main.java.config;

import main.java.enums.CreatureType;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import static main.java.enums.Property.*;

public class SimulationConfig {
/*
    private static final String PROPERTY_WEIGHT = "weight";
    private static final String PROPERTY_MAX_CAPACITY = "max-capacity";
    private static final String PROPERTY_SPEED = "speed";
    private static final String PROPERTY_FOOD_NEEDED = "food-needed";
    private static final String PROPERTY_INITIAL_COUNT = "initial-count";
    private static final String PROPERTY_WEIGHT_LOSS = "weight-loss";
*/
    private IslandConfig islandConfig;
    private final Map<CreatureType, CreatureProperties> creatureProperties = new HashMap<>();
    private long simulationInterval;

    public SimulationConfig(String fileName) {
        initializeConfig(fileName);
    }

    public IslandConfig getIslandConfig() {
        return islandConfig;
    }

    public Map<CreatureType, CreatureProperties> getCreatureProperties() {
        return creatureProperties;
    }

    public CreatureProperties getCreaturePropertiesByType(CreatureType creatureType) {
        return creatureProperties.getOrDefault(creatureType, null);
    }

    public long getSimulationInterval() {
        return simulationInterval;
    }

    private void initializeConfig(String fileName) {
        Properties properties = loadProperties(fileName);
        loadIslandConfig(properties);
        loadPropertiesCreatures(properties);
        simulationInterval = getPropertyIntValueOrNull(properties, "simulation.interval");
    }

    private Properties loadProperties(String fileName) {
        Properties properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("File not found: " + fileName);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Error loading properties file: " + fileName, e);
        }
        return properties;
    }

    private void loadIslandConfig(Properties properties) {
        islandConfig = IslandConfig.builder()
                .width(getPropertyIntValueOrNull(properties, "island.width"))
                .height(getPropertyIntValueOrNull(properties,"island.height"))
                .build();
    }

    private void loadPropertiesCreatures(Properties properties) {
        for (CreatureType creatureType : CreatureType.values()) {
            try {
                creatureProperties.put(creatureType, CreatureProperties.builder()
                        // .name(name)
                        .initialCount(getPropertyIntValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_INITIAL_COUNT.getValue()))
                        .weight(getPropertyFloatValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_WEIGHT.getValue()))
                        .maxCapacity(getPropertyIntValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_MAX_CAPACITY.getValue()))
                        .speed(getPropertyIntValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_SPEED.getValue()))
                        .foodNeeded(getPropertyFloatValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_FOOD_NEEDED.getValue()))
                        .weightLoss(getPropertyFloatValueOrNull(properties, creatureType.getValue() + "." + PROPERTY_WEIGHT_LOSS.getValue()))
                        .eatingProbabilityMap(loadProbabilityEatingMapByCreature(properties, creatureType))
                        .build());
            } catch (Exception e) {
                System.out.println(creatureType.getValue() + " " + e.getMessage());
            }
        }
    }

    private Map<CreatureType, Float> loadProbabilityEatingMapByCreature(Properties properties, CreatureType creatureType) {
        Map<CreatureType, Float> probabilityEatingMap = new HashMap<>();
        for (CreatureType creatureVictim : CreatureType.values()) {
            String propertyName = creatureType.getValue() + ".eats." + creatureVictim.getValue() + ".probability";
            if (properties.containsKey(propertyName)) {
                probabilityEatingMap.put(creatureVictim, getPropertyFloatValueOrNull(properties, propertyName));
            }
        }
        return probabilityEatingMap;
    }

    private String getPropertyValueOrNull(Properties properties, String propertyName) {
        try {
            return properties.getProperty(propertyName);
        } catch (Exception e) {
            System.out.println("Error getting property: " + propertyName + ": " + e.getMessage());
            return null;
        }
    }

    private Float getPropertyFloatValueOrNull(Properties properties, String propertyName) {
        try {
            return Float.parseFloat(getPropertyValueOrNull(properties, propertyName));
        } catch (NumberFormatException e) {
            System.out.println("Error getting property: " + propertyName + ": " + e.getMessage());
            throw new RuntimeException("Error getting property: " + propertyName, e);
        }
    }

    private Integer getPropertyIntValueOrNull(Properties properties, String propertyName) {
        try {
            String value = getPropertyValueOrNull(properties, propertyName);
            if (value == null) {
                return null;
            }
            return Integer.parseInt(getPropertyValueOrNull(properties, propertyName));
        } catch (NumberFormatException e) {
            System.out.println("Error getting property: " + propertyName + ": " + e.getMessage());
            throw new RuntimeException("Error getting property: " + propertyName, e);
        }
    }
}
