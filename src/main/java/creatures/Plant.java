package main.java.creatures;

import main.java.config.CreatureProperties;
import main.java.enums.CreatureType;
import main.java.model.Island;
import main.java.model.Location;
import main.java.move.Movable;

public class Plant extends Creature {
   // private Location currentLocation;
    private float growthRate;
/*
    public Plant(float weight, int maxCapacity, float growthRate) {
        super(weight, maxCapacity);
        this.growthRate = growthRate;
    }
*/
    public Plant(CreatureProperties properties, Movable movable) {
        super(properties, movable);
        this.growthRate = properties.getGrowthRate();
    }

    @Override
    public CreatureType getCreatureType() {
        return CreatureType.PLANT;
    }

    @Override
    public boolean canMove() {
        return false;
    }

    @Override
    public Location move(Island island) {
        return currentLocation;
    }

    @Override
    public void eat(Location location, CreatureProperties creatureProperties) {
        return;
    }

    @Override
    public Plant reproduce(Location location) {
        weight *= growthRate;
        return this;
    }
}
