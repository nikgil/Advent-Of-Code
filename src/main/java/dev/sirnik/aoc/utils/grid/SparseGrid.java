package dev.sirnik.aoc.utils.grid;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SparseGrid<T> {
    private static final int[][] DIRECTIONS = { { 1, 0 }, { -1, 0 }, { 0, 1 },
        { 0, -1 } };

    private Map<T, Coordinate> coords;
    private Map<Integer, Map<Integer, T>> map;

    private int[] minXY;
    private int[] maxXY;

    private long fillSize;

    private int maxStringLength;

    public SparseGrid() {
        this.coords = new HashMap<>();
        this.map = new HashMap<>();

        this.minXY = new int[2];
        this.maxXY = new int[2];

        this.fillSize = 0;
        this.maxStringLength = 0;
    }

    public static <T> SparseGrid<T> copy(SparseGrid<T> grid) {
        SparseGrid<T> newGrid = new SparseGrid<>();

        for (Map.Entry<T, Coordinate> entry : grid.coords.entrySet()) {
            newGrid
                .insert(
                    entry.getKey(), entry.getValue().x(), entry.getValue().y()
                );
        }
        return newGrid;
    }

    // setters

    // Assumes val is nonnull
    public void insert(
        T val,
        int x,
        int y
    ) {
        Coordinate c = new Coordinate(
            x,
            y
        );

        coords.put(val, c);

        Map<Integer, T> row = map.computeIfAbsent(y, key -> new HashMap<>());

        T prevValue = row.put(x, val);

        if (prevValue == null) {
            ++fillSize;
        } else {
            coords.remove(prevValue);
        }

        maxStringLength = Math.max(maxStringLength, val.toString().length());
        setMinMax(x, y, fillSize == 1);
    }

    public boolean remove(T val) {
        Coordinate c = coords.get(val);

        if (c == null) {
            return false;
        }

        return remove(c.x(), c.y());
    }

    // TODO: recount the min & max & maxStringLength
    public boolean remove(
        int x,
        int y
    ) {
        Map<Integer, T> row = map.get(y);

        if (row == null) {
            return false;
        }

        T val = row.remove(x);

        if (val != null) {
            coords.remove(val);
            --fillSize;
            return true;
        }

        return false;
    }

    // getters

    public Coordinate getCoordinate(T val) {
        return coords.get(val);
    }

    public T get(
        int x,
        int y
    ) {
        Map<Integer, T> targetRow = map.get(y);

        if (targetRow == null) {
            return null;
        }

        return targetRow.get(x);
    }

    // permutations
    // TODO: make sure map mutations are safe

    public void flipVertical() {
        int minY = minXY[1];
        int maxY = maxXY[1];

        while (minY < maxY) {
            Map<Integer, T> minRow = map.remove(minY);
            Map<Integer, T> maxRow = map.remove(maxY);

            if (minRow != null) {
                map.put(maxY, minRow);

                for (Map.Entry<Integer, T> entry : minRow.entrySet()) {
                    coords
                        .put(
                            entry.getValue(), new Coordinate(
                                entry.getKey(),
                                maxY
                            )
                        );
                }
            }

            if (maxRow != null) {
                map.put(minY, maxRow);

                for (Map.Entry<Integer, T> entry : maxRow.entrySet()) {
                    coords
                        .put(
                            entry.getValue(), new Coordinate(
                                entry.getKey(),
                                minY
                            )
                        );
                }
            }

            minY++;
            maxY--;
        }
    }

    public void flipHorizontal() {
        int minX = minXY[0];
        int maxX = maxXY[0];

        for (Map.Entry<Integer, Map<Integer, T>> rowEntry : map.entrySet()) {
            Map<Integer, T> row = rowEntry.getValue();
            int itrMinX = minX;
            int itrMaxX = maxX;

            while (itrMinX < itrMaxX) {
                T minVal = row.remove(itrMinX);
                T maxVal = row.remove(itrMaxX);

                if (minVal != null) {
                    row.put(itrMaxX, minVal);
                    coords
                        .put(
                            minVal, new Coordinate(
                                itrMaxX,
                                rowEntry.getKey()
                            )
                        );
                }

                if (maxVal != null) {
                    row.put(itrMinX, maxVal);
                    coords
                        .put(
                            maxVal, new Coordinate(
                                itrMinX,
                                rowEntry.getKey()
                            )
                        );
                }

                --itrMaxX;
                ++itrMinX;
            }
        }
    }

    public void transpose() {
        // While there is a better way for this probably I'll just recreate a
        // new grid
        SparseGrid<T> newGrid = new SparseGrid<>();

        for (Map.Entry<T, Coordinate> entry : coords.entrySet()) {
            newGrid
                .insert(
                    entry.getKey(), entry.getValue().y(), entry.getValue().x()
                );
        }

        this.coords = newGrid.coords;
        this.fillSize = newGrid.fillSize;
        this.map = newGrid.map;
        this.minXY = newGrid.minXY;
        this.maxXY = newGrid.maxXY;
        this.maxStringLength = newGrid.maxStringLength;
    }

    public void rotate() {
        transpose();
        flipVertical();
    }

    // other utilities

    public Set<T> getAllValues() {
        return coords.keySet();
    }

    public int[][] getBoardSize() {
        return new int[][] { { minXY[0], minXY[1] }, { maxXY[0], maxXY[1] } };
    }

    public boolean isPointInsideGrid(
        int x,
        int y
    ) {
        boolean isXOut = x < minXY[0] || x > maxXY[0];
        boolean isYOut = y < minXY[1] || y > maxXY[1];

        return !isXOut && !isYOut;
    }

    public Set<T> getNeighbours(T t) {
        Coordinate c = coords.get(t);

        if (c == null) {
            return Collections.emptySet();
        }

        return getNeighbours(c.x(), c.y());
    }

    public Set<T> getNeighbours(
        int x,
        int y
    ) {
        Set<T> set = new HashSet<>();

        for (int[] direction : DIRECTIONS) {
            int targetX = x + direction[0];
            int targetY = y + direction[1];

            T t = get(targetX, targetY);

            if (t != null) {
                set.add(t);
            }
        }

        return set;
    }

    public String renderMap() {
        String format = "%" + maxStringLength + "s";
        StringBuilder sb = new StringBuilder();

        for (int y = maxXY[1]; y >= minXY[1]; y--) {
            Map<Integer, T> row = map.getOrDefault(y, Collections.emptyMap());

            for (int x = minXY[0]; x <= maxXY[1]; x++) {
                T t = row.get(x);
                String val = String
                    .format(format, t == null ? "" : t.toString());
                sb.append("[").append(val).append("]");
            }

            sb.append("\n");
        }

        return sb.toString();
    }

    public long getSize() {
        return fillSize;
    }

    private void setMinMax(
        int x,
        int y,
        boolean isFirstAddition
    ) {
        if (isFirstAddition) {
            minXY[0] = x;
            minXY[1] = y;

            maxXY[0] = x;
            maxXY[1] = y;
        } else {
            minXY[0] = Math.min(minXY[0], x);
            minXY[1] = Math.min(minXY[1], y);

            maxXY[0] = Math.max(maxXY[0], x);
            maxXY[1] = Math.max(maxXY[1], y);
        }
    }
}
