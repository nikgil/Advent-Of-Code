package dev.sirnik.aoc.y2026;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Coordinate;
import dev.sirnik.aoc.utils.grid.Direction;
import dev.sirnik.aoc.utils.grid.SparseGrid;

public class Day9 extends Day {

    private Map<Character, Pipe> pipes = Map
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

    private Set<Coordinate> damaged = new HashSet<>();
    private Queue<Coordinate> toCheck = new ArrayDeque<>();
    private Deque<Placement> placed = new ArrayDeque<>();

    public Day9() {
        super(9);
    }

    @Override
    public void solvePart1(String[] input) {
        SparseGrid<Pipe> pipeGrid = getDefinitiveGrid(input);

        long out = 0L;

        for (Pipe p : pipeGrid.getAllValues()) {
            out += getPower(p, pipeGrid);
        }

        System.out.println(out);
    }

    @Override
    public void solvePart2(String[] input) {
        SparseGrid<Pipe> pipeGrid = getDefinitiveGrid(input);
        pipeGrid = solveByLookAhead(pipeGrid) ? pipeGrid : null;

        long out = 0L;

        if (pipeGrid != null) {
            for (Pipe p : pipeGrid.getAllValues()) {
                out += getPower(p, pipeGrid);
            }
        }

        System.out.println(out);
    }

    private static record Placement(
        Coordinate at,
        Pipe before
    ) {
    }

    private boolean solveByLookAhead(SparseGrid<Pipe> grid) {
        damaged.clear();
        toCheck.clear();
        placed.clear();

        for (Pipe p : grid.getAllValues()) {
            if (p.appearance() == '.') {
                damaged.add(grid.getCoordinate(p));
            }
        }

        boolean progress = true;

        while (progress) {
            progress = false;

            for (Coordinate at : List.copyOf(damaged)) {
                if (!damaged.contains(at)) {
                    continue;
                }

                List<Pipe> survivors = options(grid, at)
                    .stream()
                    .filter(shape -> survivesTrial(grid, at, shape))
                    .toList();

                if (survivors.isEmpty()) {
                    return false;
                }

                if (survivors.size() == 1) {
                    place(grid, at, survivors.get(0));

                    if (!propagate(grid)) {
                        return false;
                    }

                    progress = true;
                }
            }
        }

        return isGridComplete(grid);
    }

    private List<Pipe> options(
        SparseGrid<Pipe> grid,
        Coordinate at
    ) {
        return pipes
            .values()
            .stream()
            .filter(shape -> canBePlaced(shape, grid, at.x(), at.y()))
            .filter(shape -> !closesLoopTooEarly(grid, at, shape))
            .toList();
    }

    private boolean closesLoopTooEarly(
        SparseGrid<Pipe> grid,
        Coordinate at,
        Pipe shape
    ) {
        return damaged.size() > 1
            && findOpenEnd(
                grid, at, shape.validDirections().iterator().next()
            ) == null;
    }

    private Coordinate findOpenEnd(
        SparseGrid<Pipe> grid,
        Coordinate start,
        Direction heading
    ) {
        Coordinate current = step(start, heading);

        while (!current.equals(start)) {
            Pipe next = grid.get(current.x(), current.y());

            if (next == null || next.val() < 0L) {
                return current;
            }

            heading = next
                .getOtherDirection(Direction.getOppositeDirection(heading));
            current = step(current, heading);
        }

        return null;
    }

    private Coordinate step(
        Coordinate c,
        Direction d
    ) {
        int[] vector = Direction.directionTo2DVector(d);

        return c.relativeCoordinate(vector[0], vector[1]);
    }

    private void place(
        SparseGrid<Pipe> grid,
        Coordinate at,
        Pipe shape
    ) {
        Pipe before = grid.get(at.x(), at.y());

        grid
            .insert(
                new Pipe(
                    before.comparatorVal(),
                    shape
                ), at.x(), at.y()
            );
        damaged.remove(at);
        placed
            .push(
                new Placement(
                    at,
                    before
                )
            );

        for (Direction d : List
            .of(
                Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT
            )) {
            toCheck.add(step(at, d));
        }

        for (Direction d : shape.validDirections()) {
            Coordinate end = findOpenEnd(grid, at, d);

            if (end != null) {
                toCheck.add(end);
            }
        }
    }

    private boolean propagate(SparseGrid<Pipe> grid) {
        while (!toCheck.isEmpty()) {
            Coordinate at = toCheck.poll();

            if (!damaged.contains(at)) {
                continue;
            }

            List<Pipe> options = options(grid, at);

            if (options.isEmpty()) {
                toCheck.clear();
                return false;
            }

            if (options.size() == 1) {
                place(grid, at, options.get(0));
            }
        }

        return true;
    }

    private boolean survivesTrial(
        SparseGrid<Pipe> grid,
        Coordinate at,
        Pipe shape
    ) {
        int mark = placed.size();

        place(grid, at, shape);
        boolean survived = propagate(grid);

        while (placed.size() > mark) {
            Placement p = placed.pop();

            grid.insert(p.before(), p.at().x(), p.at().y());
            damaged.add(p.at());
        }

        return survived;
    }

    private boolean isGridComplete(SparseGrid<Pipe> grid) {
        long obstructions = 0L;
        Pipe randomStarter = null;

        for (Pipe p : grid.getAllValues()) {
            if (p.appearance() == '#') {
                ++obstructions;
            } else if (randomStarter == null && p.val() > 0) {
                randomStarter = p;
            } else if (p.appearance() == '.') {
                return false;
            }
        }

        if (randomStarter == null) {
            return false;
        }

        Set<Pipe> set = new HashSet<>();
        Queue<Pipe> queue = new LinkedList<>();

        queue.offer(randomStarter);
        set.add(randomStarter);

        while (!queue.isEmpty()) {
            Pipe polled = queue.poll();
            Set<Coordinate> coordinatesSet = new HashSet<>();

            for (Direction d : polled.validDirections) {
                int[] vector = Direction.directionTo2DVector(d);
                coordinatesSet
                    .add(
                        grid
                            .getCoordinate(polled)
                            .relativeCoordinate(vector[0], vector[1])
                    );
            }

            Set<Pipe> neighbours = grid.getNeighbours(polled);

            for (Pipe p : neighbours) {
                if (p.val() < 0L) {
                    continue;
                }

                if (!coordinatesSet.contains(grid.getCoordinate(p))) {
                    continue;
                }

                if (set.add(p)) {
                    queue.offer(p);
                }
            }
        }

        return obstructions + set.size() == grid.getSize();
    }

    private SparseGrid<Pipe> getDefinitiveGrid(String[] input) {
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
            keepIterating = iterateOverGrid(pipeGrid).madeChange();
        }

        return pipeGrid;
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

    private IterationResult iterateOverGrid(SparseGrid<Pipe> grid) {
        boolean madeChanges = false;
        boolean foundStuckSquare = false;
        boolean isFinished = true;
        int[][] boardDimensions = grid.getBoardSize();

        for (int y = boardDimensions[0][1]; y <= boardDimensions[1][1]; y++) {
            for (int x = boardDimensions[0][0]; x <= boardDimensions[1][0]; x++) {
                Pipe p = grid.get(x, y);

                if (p == null || p.appearance() != '.') {
                    continue;
                }

                boolean maybeStuckSquare = true;
                Pipe chosen = null;

                for (Pipe alt : pipes.values()) {
                    if (canBePlaced(alt, grid, x, y)) {
                        if (chosen == null) {
                            chosen = alt;
                            maybeStuckSquare = false;
                        } else {
                            chosen = null;
                            break;
                        }
                    }
                }

                if (maybeStuckSquare) {
                    foundStuckSquare = true;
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
                } else {
                    isFinished = false;
                }
            }
        }

        return new IterationResult(
            madeChanges,
            foundStuckSquare,
            isFinished
        );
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

        public Direction getOtherDirection(Direction d) {
            Direction[] arr = validDirections.toArray(new Direction[0]);

            if (d == arr[0]) {
                return arr[1];
            }

            if (d == arr[1]) {
                return arr[0];
            }

            return null;
        }

        @Override
        public String toString() {
            return appearance + "";
        }
    }

    private static record IterationResult(
        boolean madeChange,
        boolean foundBlockedSquare,
        boolean isFinished
    ) {
    }
}
