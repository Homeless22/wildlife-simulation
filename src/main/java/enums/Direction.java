package main.java.enums;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public enum Direction {
    RIGHT(1, 1, 0),
    UP(2, 0, -1),    // В компьютерной графике Y часто идет сверху вниз
    LEFT(3, -1, 0),
    DOWN(4, 0, 1);

    private final int value;
    private final int dx;
    private final int dy;

    Direction(int value, int dx, int dy) {
        this.value = value;
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public static Direction of(int value) {
        return Arrays.stream(values())
                .filter(direction -> direction.value == value)
                .findFirst()
                .orElse(null);
    }

    public static Direction random() {
        Direction[] directions = values();
        return Direction.of(ThreadLocalRandom.current().nextInt(1, 4));
    }
}
