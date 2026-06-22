package main.java.creatures.predators;

import main.java.config.CreatureProperties;
import main.java.creatures.Animal;
import main.java.move.Movable;

public abstract class Predator extends Animal {
    public Predator(CreatureProperties properties, Movable movable) {
        super(properties, movable);
    }
}
