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

        for(int y = 0; y < grid.length; y++) {
            for(int x = 0; x < grid[y].length; x++) {
                if(grid[y][x] != '#') {
                    continue;
                }
                
                totalSum += calculate(grid, x, y);
            }
        }

        System.out.println(totalSum);
    }

    @Override
    public void solvePart2(String[] input) {
        // TODO
    }

    private long calculate(Character[][] grid, int x, int y) {
        BiPredicate<int[], Character[][]> predicate = (pos, map) ->  map[pos[1]][pos[0]] == '#';

        long sum = 0L;
        int[] right = new int[]{x, y+1};
        int[] down = new int[]{x+1, y};
        int[] diagonal = new int[]{x+1, y+1};
        boolean isValid = true;

        while(isValid) {
            ValidMove rightMove = InputUtils.isGridSpaceValid(right, grid, Optional.of(predicate));
            ValidMove downMove = InputUtils.isGridSpaceValid(down, grid, Optional.of(predicate));
            ValidMove diagonalMove = InputUtils.isGridSpaceValid(diagonal, grid, Optional.of(predicate));

            boolean isSquare = 
                rightMove == ValidMove.VALID 
                && downMove == ValidMove.VALID 
                && diagonalMove == ValidMove.VALID;

            if(isSquare) {
                sum++;
            }

            right[1]++;
            down[0]++;
            diagonal[0]++;
            diagonal[1]++;

            isValid = 
                rightMove != ValidMove.X_OOB && rightMove != ValidMove.Y_OOB
                && downMove != ValidMove.X_OOB && downMove != ValidMove.Y_OOB
                && diagonalMove != ValidMove.X_OOB && diagonalMove != ValidMove.Y_OOB;
        }

        return sum;
    }
}
