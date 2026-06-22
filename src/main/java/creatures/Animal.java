package main.java.creatures;

import main.java.config.CreatureProperties;
import main.java.model.Island;
import main.java.model.Location;
import main.java.move.Movable;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public abstract class Animal extends Creature {
    private int foodEaten;
    private float foodNeeded;
/*
    public Animal(float weight, int speed, int maxCapacity, float foodNeeded) {
        super(weight, maxCapacity);
        this.speed = speed;
        this.foodNeeded = foodNeeded;
        this.foodEaten = 0;
    }
*/
    public Animal(CreatureProperties properties, Movable movable) {
        super(properties, movable);
        this.foodEaten = 0;
        this.foodNeeded = properties.getFoodNeeded();
    }

    @Override
    public boolean canMove() {
        return true;
    }
    /**
     * Перемещение животного. Количество перемещений определяется параметром speed.
     * Если полученные при перемещении координаты не валидные (выходят за границу допустимых значений)
     * Формируется список перемещений, который потом проверяется с конца на количество животных нужного типа
     * Если после последнего перемещения животное попадает на занятую локацию, то повторяется выбор направления и проверка
     * @param island
     * @return
     */
    @Override
    public Location move(Island island) {
        movable.move(island, this);
        return this.getCurrentLocation();
    }

    @Override
    public void eat(Location location, CreatureProperties creatureProperties) {
        try {
            //Если существо мертво
            if (!isAlive()) return;

            List<Creature> allCreatures = new ArrayList<>(location.getCreatures());

            //Ищем всех живых существ в месте кормления, которых может съесть существо
            List<? extends Creature> victimCreatures = allCreatures.stream()
                    .filter(creature -> (creature != null && this != creature && creature.isAlive() && creatureProperties.getEatingProbabilityMap().containsKey(creature.getCreatureType()) && creatureProperties.getEatingProbabilityMap().get(creature.getCreatureType()) > 0))
                    .collect(Collectors.toList());

            if (victimCreatures.isEmpty()) {
                //Не ел
                return;
            }

            //Выбираем случайное животное, которое съедим
            Collections.shuffle(victimCreatures);
            int indexVictim = victimCreatures.size() == 1 ? 0 : ThreadLocalRandom.current().nextInt(0, victimCreatures.size() - 1);

            Creature creatureVictim = victimCreatures.get(indexVictim);
            if (ThreadLocalRandom.current().nextInt(0, 100) <= creatureProperties.getEatingProbabilityMap().get(creatureVictim.getCreatureType())) {
                gainWeight(creatureVictim.getWeight());
                creatureVictim.setWeight(0);
            }
        } catch (Exception e) {
            System.out.println("Anumal.eat");
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public Animal reproduce(Location location) {
        return null;
/*
        location.getCreaturesByType(getCreatureType()).stream()
                .filter(creature -> creature != this && creature.isAlive() && creature.getWeight() >= this.getWeight())
                        .
    forEach(creature -> {})
        return null;
*/
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public float getFoodNeeded() {
        return foodNeeded;
    }

    public void setFoodNeeded(float foodNeeded) {
        this.foodNeeded = foodNeeded;
    }

    public int getFoodEaten() {
        return foodEaten;
    }

    public void setFoodEaten(int foodEaten) {
        this.foodEaten = foodEaten;
    }

    @Override
    public String toString() {
        return "Animal{" +
                ", weight=" + weight +
                ", maxCapacity=" + maxCapacity +
                ", speed=" + speed +
                ", foodEaten=" + foodEaten +
                ", foodNeeded=" + foodNeeded +
                ", isAlive=" + isAlive +
                "}";
    }
}
