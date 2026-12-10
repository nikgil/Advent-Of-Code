package dev.sirnik.aoc.utils.grid;

public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT,
    NO_MOVE;

    private static final int[][] DIRECTIONS = { { 1, 0 }, { 0, 1 }, { -1, 0 },
        { 0, -1 }, { 0, 0 } };

    public static Direction getOppositeDirection(Direction dir) {
        switch (dir) {
            case DOWN:
                return UP;
            case LEFT:
                return RIGHT;
            case NO_MOVE:
                return null;
            case RIGHT:
                return LEFT;
            case UP:
                return DOWN;
        }

        return null;
    }

    public static int[] directionTo2DVector(Direction dir) {
        switch (dir) {
            case DOWN:
                return DIRECTIONS[3];
            case LEFT:
                return DIRECTIONS[2];
            case NO_MOVE:
                return DIRECTIONS[4];
            case RIGHT:
                return DIRECTIONS[0];
            case UP:
                return DIRECTIONS[1];
        }

        return DIRECTIONS[4];
    }
}
