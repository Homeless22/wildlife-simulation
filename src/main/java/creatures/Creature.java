package main.java.creatures;

import main.java.config.CreatureProperties;
import main.java.enums.CreatureType;
import main.java.enums.GroupingStrategy;
import main.java.model.Island;
import main.java.model.Location;
import main.java.move.Movable;

public abstract class Creature {
    protected Location currentLocation;
    protected float weight;
    protected boolean isAlive;
    protected int speed;

    protected long count;
    protected float maxWeight;
    protected int maxCapacity;

    protected final Movable movable;

    public Creature(CreatureProperties properties, Movable movable) {
        this.weight =  properties.getWeight();
        this.maxCapacity = properties.getMaxCapacity();
        this.maxWeight = properties.getWeight();
        this.speed = properties.getSpeed();
        isAlive = true;
        count = 1;
        this.movable = movable;
    }

    public abstract CreatureType getCreatureType();
    public abstract boolean canMove();
    public abstract Location move(Island island);
    public abstract void eat(Location location, CreatureProperties creatureProperties);
    public abstract Creature reproduce(Location location);

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void gainWeight(float weight) {
        this.weight = Math.max(this.weight + weight, maxWeight);
    }

    public void loseWeight(float weight) {
        this.weight = Math.max(this.weight - weight, 0);
        if (this.weight <= 0) {
            isAlive = false;
        }
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public void setCurrentLocation(Location location) {
        currentLocation = location;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCount(long count) {
        if (GroupingStrategy.UNIQUE.equals(getCreatureType().getGroupingStrategy())) {
            return;
        }
        this.count = count;
    }

    public long getCount() {
        return count;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public String toString() {
        return "Creature{" +
                "type=" + getCreatureType() +
                ", weight=" + weight +
                ", maxCapacity=" + maxCapacity +
                ", isAlive=" + isAlive +
                '}';
    }
}
