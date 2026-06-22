package main.java.creatures.herbivores;

import main.java.config.CreatureProperties;
import main.java.creatures.Animal;
import main.java.move.Movable;

public abstract class Herbivore extends Animal {
    public Herbivore(CreatureProperties properties, Movable movable) {
        super(properties, movable);
    }
}
