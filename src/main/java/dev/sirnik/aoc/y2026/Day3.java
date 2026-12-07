package dev.sirnik.aoc.y2026;

import java.util.Optional;
import java.util.function.BiPredicate;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.InputUtils;
import dev.sirnik.aoc.utils.ValidMove;

public class Day3 extends Day {

    public Day3() {
        super(3);
    }

    @Override
    public void solvePart1(String[] input) {
        Character[][] grid = InputUtils.toCharGrid(input);

        long totalSum = 0L;

        for (int y = 0; y < grid.length; y++) {
            for (int x = 0; x < grid[y].length; x++) {
                if (grid[y][x] != '#') {
                    continue;
                }

                totalSum += calculate(grid, x, y);
            }
        }

        System.out.println(totalSum);
    }

    @Override
    public void solvePart2(String[] input) {
        BiPredicate<int[], Character[][]> predicate = (
            pos,
            map) -> map[pos[1]][pos[0]] == '#';
        Character[][] grid = InputUtils.toCharGrid(input);
        long totalSum = 0L;

        for (int y1 = 0; y1 < grid.length; y1++) {
            for (int x1 = 0; x1 < grid[y1].length; x1++) {
                if (grid[y1][x1] != '#') {
                    continue;
                }

                for (int y2 = y1; y2 < grid.length; y2++) {
                    for (int x2 = x1 + 1; x2 < grid[y2].length; x2++) {
                        if (grid[y2][x2] != '#' || (y2 == y1 && x2 == x1)) {
                            continue;
                        }

                        int[] vector = getVector(x1, y1, x2, y2);

                        int x3 = x1 - vector[1];
                        int x4 = x2 - vector[1];
                        int y3 = y1 + vector[0];
                        int y4 = y2 + vector[0];

                        if (InputUtils
                            .isGridSpaceValid(
                                new int[] { x3, y3 }, grid,
                                Optional.of(predicate)
                            ) == ValidMove.VALID
                            && InputUtils
                                .isGridSpaceValid(
                                    new int[] { x4, y4 }, grid,
                                    Optional.of(predicate)
                                ) == ValidMove.VALID) {
                            totalSum++;
                        }

                    }
                }
            }
        }

        System.out.println(totalSum);
    }

    private int[] getVector(
        int x1,
        int y1,
        int x2,
        int y2
    ) {
        return new int[] { Math.abs(x2 - x1), Math.abs(y2 - y1) };
    }

    private long calculate(
        Character[][] grid,
        int x,
        int y
    ) {
        BiPredicate<int[], Character[][]> predicate = (
            pos,
            map) -> map[pos[1]][pos[0]] == '#';

        long sum = 0L;
        int[] right = new int[] { x, y + 1 };
        int[] down = new int[] { x + 1, y };
        int[] diagonal = new int[] { x + 1, y + 1 };
        boolean isValid = true;

        while (isValid) {
            ValidMove rightMove = InputUtils
                .isGridSpaceValid(right, grid, Optional.of(predicate));
            ValidMove downMove = InputUtils
                .isGridSpaceValid(down, grid, Optional.of(predicate));
            ValidMove diagonalMove = InputUtils
                .isGridSpaceValid(diagonal, grid, Optional.of(predicate));

            boolean isSquare = rightMove == ValidMove.VALID
                && downMove == ValidMove.VALID
                && diagonalMove == ValidMove.VALID;

            if (isSquare) {
                sum++;
            }

            right[1]++;
            down[0]++;
            diagonal[0]++;
            diagonal[1]++;

            isValid = rightMove != ValidMove.X_OOB
                && rightMove != ValidMove.Y_OOB
                && downMove != ValidMove.X_OOB && downMove != ValidMove.Y_OOB
                && diagonalMove != ValidMove.X_OOB
                && diagonalMove != ValidMove.Y_OOB;
        }

        return sum;
    }
}
