package main.java.creatures.herbivores;

import main.java.config.CreatureProperties;
import main.java.creatures.Animal;
import main.java.enums.CreatureType;
import main.java.model.Position;
import main.java.model.Island;
import main.java.model.Location;
import main.java.move.Movable;

public class Buffalo extends Herbivore {
    public Buffalo(CreatureProperties properties, Movable movable) {
        super(properties, movable);
    }

    @Override
    public CreatureType getCreatureType() {
        return CreatureType.BUFFALO;
    }
}

