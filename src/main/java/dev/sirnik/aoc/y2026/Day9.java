package dev.sirnik.aoc.y2026;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Coordinate;
import dev.sirnik.aoc.utils.grid.Direction;
import dev.sirnik.aoc.utils.grid.SparseGrid;

public class Day9 extends Day {

    Map<Character, Pipe> pipes = Map
        .of(
            '#', new Pipe(
                "",
                "obstruction",
                '#',
                -1L,
                Collections.emptySet()
            ),
            '.', new Pipe(
                "",
                "damaged",
                '.',
                -1L,
                Collections.emptySet()
            ),
            '|', new Pipe(
                "",
                "vertical",
                '|',
                2L,
                Set.of(Direction.UP, Direction.DOWN)
            ),
            '-', new Pipe(
                "",
                "horizontal",
                '-',
                3L,
                Set.of(Direction.LEFT, Direction.RIGHT)
            ),
            'F', new Pipe(
                "",
                "F",
                'F',
                5L,
                Set.of(Direction.DOWN, Direction.RIGHT)
            ),
            '7', new Pipe(
                "",
                "7",
                '7',
                7L,
                Set.of(Direction.DOWN, Direction.LEFT)
            ),
            'L', new Pipe(
                "",
                "L",
                'L',
                11L,
                Set.of(Direction.UP, Direction.RIGHT)
            ),
            'J', new Pipe(
                "",
                "J",
                'J',
                13L,
                Set.of(Direction.UP, Direction.LEFT)
            )
        );

    public Day9() {
        super(9);
    }

    @Override
    public void solvePart1(String[] input) {
        SparseGrid<Pipe> pipeGrid = new SparseGrid<>();

        for (int y = 0; y < input.length; y++) {
            int actualY = input.length - 1 - y;
            String row = input[y];

            for (int x = 0; x < row.length(); x++) {
                pipeGrid
                    .insert(
                        new Pipe(
                            x + "," + actualY,
                            pipes.get(row.charAt(x))
                        ), x, actualY
                    );
            }
        }

        boolean keepIterating = true;

        while (keepIterating) {
            keepIterating = iterateOverGrid(pipeGrid);
        }

        long out = 0L;

        for (Pipe p : pipeGrid.getAllValues()) {
            out += getPower(p, pipeGrid);
        }

        System.out.println(out);
    }

    @Override
    public void solvePart2(String[] input) {
        // TODO
    }

    private long getPower(
        Pipe p,
        SparseGrid<Pipe> grid
    ) {
        if (p == null || p.val() < 0L) {
            return 0L;
        }

        long basePower = p.val();

        int topEdge = grid.getBoardSize()[1][1];

        Coordinate c = grid.getCoordinate(p);

        long fromTop = topEdge - c.y();
        long fromSide = c.x() * 1000L;

        return basePower * (1L + fromTop + fromSide);
    }

    private boolean iterateOverGrid(SparseGrid<Pipe> grid) {
        boolean madeChanges = false;
        int[][] boardDimensions = grid.getBoardSize();

        for (int y = boardDimensions[0][1]; y <= boardDimensions[1][1]; y++) {
            for (int x = boardDimensions[0][0]; x <= boardDimensions[1][0]; x++) {
                Pipe p = grid.get(x, y);

                if (p == null || p.appearance() != '.') {
                    continue;
                }

                Pipe chosen = null;

                for (Pipe alt : pipes.values()) {
                    if (canBePlaced(alt, grid, x, y)) {
                        if (chosen == null) {
                            chosen = alt;
                        } else {
                            chosen = null;
                            break;
                        }
                    }
                }

                if (chosen != null) {
                    madeChanges = true;

                    grid
                        .insert(
                            new Pipe(
                                p.comparatorVal(),
                                chosen
                            ), x, y
                        );
                }
            }
        }

        return madeChanges;
    }

    private boolean canBePlaced(
        Pipe p,
        SparseGrid<Pipe> grid,
        int x,
        int y
    ) {
        if (p == null || p.val() < 0L) {
            return false;
        }

        if (!grid.isPointInsideGrid(x, y)) {
            return false;
        }

        for (Direction d : p.validDirections()) {
            int[] vector = Direction.directionTo2DVector(d);

            if (!grid.isPointInsideGrid(x + vector[0], y + vector[1])) {
                return false;
            }
        }

        Set<Pipe> neighbours = grid.getNeighbours(x, y);

        for (Pipe neighbour : neighbours) {
            if (!arePipesValidlyPlaced(
                grid.getCoordinate(neighbour), neighbour, new Coordinate(
                    x,
                    y
                ), p
            )) {
                return false;
            }
        }

        return true;
    }

    private boolean arePipesValidlyPlaced(
        Coordinate c1,
        Pipe p1,
        Coordinate c2,
        Pipe p2
    ) {
        // check if any coords from p1 will point to p2
        boolean p1PointsToP2 = false;

        for (Direction d : p1.validDirections()) {
            int[] vector = Direction.directionTo2DVector(d);

            if (c1.relativeCoordinate(vector[0], vector[1]).equals(c2)) {
                p1PointsToP2 = true;
                break;
            }
        }

        // check if any coords from p2 will point to p1
        boolean p2PointsToP1 = false;

        for (Direction d : p2.validDirections()) {
            int[] vector = Direction.directionTo2DVector(d);

            if (c2.relativeCoordinate(vector[0], vector[1]).equals(c1)) {
                p2PointsToP1 = true;
                break;
            }
        }

        // return true if neither point to each other or both point to each
        if (p1PointsToP2 == p2PointsToP1) {
            return true;
        }

        return p1.appearance() == '.' || p2.appearance() == '.';
    }

    private static record Pipe(
        String comparatorVal,
        String name,
        char appearance,
        long val,
        Set<Direction> validDirections
    ) {
        Pipe(
            String comparatorVal,
            Pipe toClone
        ) {
            this(
                comparatorVal,
                toClone.name,
                toClone.appearance,
                toClone.val,
                new HashSet<>(toClone.validDirections)
            );
        }

        @Override
        public String toString() {
            return appearance + "";
        }
    }
}
