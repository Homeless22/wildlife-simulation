package main.java.move;

import main.java.creatures.Creature;
import main.java.model.Island;
import main.java.model.Location;

public class NoMovement implements Movable {
    public Location move(Island island, Creature creature) {
        return creature.getCurrentLocation();
    }
}
