package dev.sirnik.aoc.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// TODO:
// 1. make this sparse
// 2. Make the coords part optional (would reduce populating from O(nm) to O(n))
// 3. address negative inserts
public class GenericGrid<T> {

    private static final int[][] DIRECTIONS = { { 1, 0 }, { -1, 0 }, { 0, 1 },
        { 0, -1 } };

    private Map<T, Coordinate> coords;
    private List<List<T>> map;
    private int maxStringLength;
    private int maxRowSize;
    private int filledSize;

    public GenericGrid() {
        map = new ArrayList<>();
        coords = new HashMap<>();
        maxStringLength = 0;
        maxRowSize = 0;
        filledSize = 0;
    }

    public void insert(
        T val,
        int x,
        int y
    ) {
        while (map.size() <= y) {
            map.add(new ArrayList<>());
        }

        while (map.get(y).size() < x) {
            map.get(y).add(null);
        }

        if (map.get(y).size() > x) {
            map.get(y).set(x, val);
        } else {
            map.get(y).add(val);
        }

        maxStringLength = Math.max(maxStringLength, val.toString().length());
        maxRowSize = Math.max(maxRowSize, map.get(y).size());
        coords
            .put(
                val, new Coordinate(
                    x,
                    y
                )
            );
        ++filledSize;
    }

    public int getFilledSize() {
        return filledSize;
    }

    public Coordinate getCoordinate(T t) {
        return coords.get(t);
    }

    public Set<T> getNeighbours(T t) {
        Coordinate c = getCoordinate(t);

        if (c == null) {
            return Collections.emptySet();
        }

        Set<T> set = new HashSet<>();

        for (int[] dir : DIRECTIONS) {
            int newX = c.x() + dir[0];
            int newY = c.y() + dir[1];

            T val = get(newX, newY);

            if (val != null) {
                set.add(val);
            }
        }

        return set;
    }

    public Set<T> getNeighbours(
        int x,
        int y
    ) {
        Set<T> set = new HashSet<>();

        for (int[] dir : DIRECTIONS) {
            int newX = x + dir[0];
            int newY = y + dir[1];

            T val = get(newX, newY);

            if (val != null) {
                set.add(val);
            }
        }

        return set;
    }

    public T get(
        int x,
        int y
    ) {
        if (y < 0 || y >= map.size()) {
            return null;
        }

        if (x < 0 || x >= map.get(y).size()) {
            return null;
        }

        return map.get(y).get(x);
    }

    public void flipVertical() {
        for (int i = 0; i < map.size() / 2; i++) {
            int revIdx = map.size() - 1 - i;

            List<T> lst1 = map.get(i);
            List<T> lst2 = map.get(revIdx);

            map.set(i, lst2);
            map.set(revIdx, lst1);

            for (T t : lst1) {
                coords
                    .put(
                        t, new Coordinate(
                            coords.get(t).x(),
                            revIdx
                        )
                    );
            }

            for (T t : lst2) {
                coords
                    .put(
                        t, new Coordinate(
                            coords.get(t).x(),
                            i
                        )
                    );
            }
        }
    }

    public void flipHorizontal() {
        for (int j = 0; j < map.size(); j++) {
            List<T> row = map.get(j);

            for (int i = 0; i < row.size() / 2; i++) {
                int revIdx = row.size() - 1 - i;
                T val1 = row.get(i);
                T val2 = row.get(revIdx);

                row.set(i, val2);
                row.set(revIdx, val1);

                coords
                    .put(
                        val1, new Coordinate(
                            revIdx,
                            j
                        )
                    );
                coords
                    .put(
                        val2, new Coordinate(
                            i,
                            j
                        )
                    );
            }
        }
    }

    public void transpose() {
        // While there is a better way for this probably I'll just recreate a
        // new grid
        GenericGrid<T> newGrid = new GenericGrid<>();

        for (Map.Entry<T, Coordinate> entry : coords.entrySet()) {
            newGrid
                .insert(
                    entry.getKey(), entry.getValue().y(), entry.getValue().x()
                );
        }

        this.coords = newGrid.coords;
        this.filledSize = newGrid.filledSize;
        this.map = newGrid.map;
        this.maxRowSize = newGrid.maxRowSize;
        this.maxStringLength = newGrid.maxStringLength;
    }

    // rotates 90 clockwise
    public void rotate() {
        transpose();
        flipVertical();
    }

    public void printMap() {
        System.out.println(renderMap());
    }

    private String renderMap() {
        String format = "%" + maxStringLength + "s";
        StringBuilder sb = new StringBuilder();

        for (int i = map.size() - 1; i >= 0; i--) {
            for (int j = 0; j < maxRowSize; j++) {
                T t = map.get(i).size() > j ? map.get(i).get(j) : null;
                String val = String
                    .format(format, t == null ? "" : t.toString());
                sb.append("[").append(val).append("]");
            }

            sb.append("\n");
        }

        return sb.toString();
    }

    public static record Coordinate(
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

        public Coordinate addVector(
            int x,
            int y
        ) {
            return new Coordinate(
                this.x() + x,
                this.y() + y
            );
        }

        public int[] getDelta(Coordinate other) {
            return new int[] { other.x() - this.x(), other.y() - this.y() };
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        NO_MOVE
    }
}
