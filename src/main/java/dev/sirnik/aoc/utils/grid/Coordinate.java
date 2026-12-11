package dev.sirnik.aoc.utils.grid;

public record Coordinate(
    int x,
    int y
) {
    public Direction[] getRelativeDirection(Coordinate other) {
        Direction horizontalDirection = other.x() > this.x()
            ? Direction.RIGHT
            : other.x() == this.x()
                ? Direction.NO_MOVE
                : Direction.LEFT;
        Direction veticalDirection = other.y() > this.y()
            ? Direction.UP
            : other.y() == this.y()
                ? Direction.NO_MOVE
                : Direction.DOWN;

        return new Direction[] { horizontalDirection, veticalDirection };
    }

    public Coordinate relativeCoordinate(
        int x,
        int y
    ) {
        return new Coordinate(
            this.x() + x,
            this.y() + y
        );
    }

    public int[] getDistance(Coordinate other) {
        return new int[] { other.x() - this.x(), other.y() - this.y() };
    }

    @Override
    public String toString() {
        return x + "," + y;
    }
}
