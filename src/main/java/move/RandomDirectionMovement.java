package main.java.move;

import main.java.creatures.Creature;
import main.java.enums.Direction;
import main.java.model.Island;
import main.java.model.Location;
import main.java.model.Position;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RandomDirectionMovement implements Movable {
    @Override
    public Location move(Island island, Creature creature) {
        try {
            List<Position> path = new ArrayList();
            //Текущая позиция животного
            Position currentPostition = creature.getCurrentLocation().getPosition();
            Position startPostition = currentPostition;
            int stepsRemaining = creature.getSpeed();
            //Добавляем стартовую точку пути
            path.add(currentPostition);
            //Повторяем пока есть шаги
            while (stepsRemaining > 0) {
                //ищем следующую валидную позицию
                Position nextPosition = tryFindValidMove(island, currentPostition);
                if (nextPosition == null) {
                    break;
                }
                currentPostition = nextPosition;
                stepsRemaining--;
            }
            if (!currentPostition.equals(startPostition)) {
                island.getLocation(startPostition).removeCreature(creature);
                island.getLocation(currentPostition).addCreature(creature);
                creature.setCurrentLocation(island.getLocation(currentPostition));
            }
            return creature.getCurrentLocation();
        } catch (Exception e) {
            System.out.println("RandomDirectionMovement.move: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    /**
     * Метод, который возвращает следущую валидную позицию. Если такая не найдена, то возвращается null
     * @param island - остров
     * @param currentPosition - текущая позиция
     * @return - новая позиция
     */
    private Position tryFindValidMove(Island island, Position currentPosition) {
        //Сет направлений по которым уже сделаны попытки перемещений
        Set<Direction> triedDirections = new HashSet<>();
        while (triedDirections.size() < Direction.values().length) {
            Direction direction = Direction.random();
            if (!triedDirections.contains(direction)) {
                triedDirections.add(direction);
                Position nextPosition = currentPosition.getNextPosition(direction);
                if (island.isValidPosition(nextPosition)) {
                    return nextPosition;
                }
            }
        }
        return null; // Не нашли валидного направления
    }
}
