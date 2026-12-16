package dev.sirnik.aoc.y2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Coordinate;
import dev.sirnik.aoc.utils.grid.Direction;

public class Day10 extends Day {

    public Day10() {
        super(10);
    }

    @Override
    public void solvePart1(String[] input) {
        List<List<MapGrid>> grids = new ArrayList<>();

        for (int i = 0; i < input.length;) {
            List<MapGrid> lst = new ArrayList<>();

            grids.add(lst);

            int len = getHeightOfMap(input, i);
            int rowLength = input[i].length();

            for (int j = 0; j < rowLength - 1; j += len - 1) {
                lst
                    .add(
                        new MapGrid(
                            input,
                            i,
                            i + len - 1,
                            j,
                            j + len - 1
                        )
                    );
            }

            i += len + 1;
        }

        long sum = 1L;

        for (List<MapGrid> grid : grids) {
            long localSum = 0L;

            for (MapGrid g : grid) {
                localSum += g.bfsToExit();
            }

            sum *= localSum;
        }

        System.out.println(sum);
    }

    @Override
    public void solvePart2(String[] input) {
        // TODO
    }

    private int getHeightOfMap(
        String[] in,
        int startIdx
    ) {
        int len = 0;
        int idx = startIdx;

        while (idx < in.length && !in[idx].isEmpty()) {
            len++;
            idx++;
        }

        return len;
    }

    private static class MapGrid {
        private char[][] grid;
        private Coordinate exit;
        private Coordinate start;

        MapGrid(
            String[] input,
            int startR,
            int endR,
            int startC,
            int endC
        ) {
            grid = new char[endR - startR + 1][endC - startC + 1];

            for (int r = startR; r <= endR; r++) {
                String row = input[r];

                for (int c = startC; c <= endC; c++) {
                    char value = row.charAt(c);

                    grid[r - startR][c - startC] = value;

                    if (value == '@') {
                        start = new Coordinate(
                            c - startC,
                            r - startR
                        );
                    } else if (value == 'S') {
                        exit = new Coordinate(
                            c - startC,
                            r - startR
                        );
                    }
                }
            }
        }

        private long bfsToExit() {
            Set<Coordinate> used = new HashSet<>();
            Queue<Coordinate> frontier = new LinkedList<>();

            frontier.offer(start);
            used.add(start);
            long count = 0L;

            while (!frontier.isEmpty()) {
                int size = frontier.size();

                for (int i = 0; i < size; i++) {
                    Coordinate c = frontier.poll();

                    if (c.equals(exit)) {
                        return count;
                    }

                    for (Direction d : Direction.values()) {
                        int[] vector = Direction.directionTo2DVector(d);

                        Coordinate next = c
                            .relativeCoordinate(vector[0], vector[1]);
                        if (canMoveToCoordinate(next) && used.add(next)) {
                            frontier.offer(next);
                        }
                    }
                }

                ++count;
            }

            return -1L;
        }

        private boolean canMoveToCoordinate(Coordinate c) {
            if (c.x() < 0 || c.y() < 0) {
                return false;
            }

            if (c.y() >= grid.length || c.x() >= grid[c.y()].length) {
                return false;
            }

            return grid[c.y()][c.x()] != '#';
        }
    }
}
