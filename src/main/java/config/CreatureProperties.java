package main.java.config;

import main.java.enums.CreatureType;

import java.util.Map;

public class CreatureProperties {
    String name;
    private int initialCount;
    private float weight;
    private int speed;
    private int maxCapacity;
    private float foodNeeded;
    private float weightLoss;

    private float growthRate;

    private Map<CreatureType, Float> eatingProbabilityMap;

    private CreatureProperties() {
    }

    public static Builder builder() {
        return new CreatureProperties().new Builder();
    }

    public class Builder {

        private Builder() {
        }

        public Builder weight(float weight) {
            CreatureProperties.this.weight = weight;
            return this;
        }

        public Builder initialCount(int initialCount) {
            CreatureProperties.this.initialCount = initialCount;
            return this;
        }

        public Builder speed(int speed) {
            CreatureProperties.this.speed = speed;
            return this;
        }

        public Builder maxCapacity(int maxCapacity) {
            CreatureProperties.this.maxCapacity = maxCapacity;
            return this;
        }

        public Builder foodNeeded(float foodNeeded) {
            CreatureProperties.this.foodNeeded = foodNeeded;
            return this;
        }

        public Builder weightLoss(float weightLoss) {
            CreatureProperties.this.weightLoss = weightLoss;
            return this;
        }

        public Builder growthRate(float growthRate) {
            CreatureProperties.this.growthRate = growthRate;
            return this;
        }

        public Builder eatingProbabilityMap(Map<CreatureType, Float> eatingProbabilityMap) {
            CreatureProperties.this.eatingProbabilityMap = eatingProbabilityMap;
            return this;
        }

        public CreatureProperties build() {
            return CreatureProperties.this;
        }
    }

    public int getInitialCount() {
        return initialCount;
    }

    public String getName() {
        return name;
    }

    public float getWeight() {
        return weight;
    }

    public int getSpeed() {
        return speed;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public float getFoodNeeded() {
        return foodNeeded;
    }

    public float getGrowthRate() {
        return growthRate;
    }

    public Map<CreatureType, Float> getEatingProbabilityMap() {
        return eatingProbabilityMap;
    }

    @Override
    public String toString() {
        return "CreatureProperties: {" +
                "name='" + name + '\'' +
                ", initialCount=" + initialCount +
                ", weight=" + weight +
                ", speed=" + speed +
                ", maxCapacity=" + maxCapacity +
                ", foodNeeded=" + foodNeeded +
                ", eatingProbabilityMap=" + eatingProbabilityMap +
                '}';
    }
}