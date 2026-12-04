package dev.sirnik.aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import dev.sirnik.aoc.DayTest;

public class Day3Test extends DayTest {

    public Day3Test() {
        super(new Day3());
    }
    
    // Part 1
    @Test 
    public void runTest1A() {
        // Given
        String[] input = """
#...#
.....
.....
.....
#...#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("1", output);

    }
    
    @Test 
    public void runTest1B() {
        // Given
        String[] input = """
.#..#
.....
.....
.#..#
.....
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("1", output);

    }

    @Test 
    public void runTest1C() {
        // Given
        String[] input = """
.....
.....
.##..
.##..
.....
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("1", output);

    }

    @Test 
    public void runTest1D() {
        // Given
        String[] input = """
#.###
.##.#
##.##
.#.#.
.##.#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("1", output);

    }

    @Test 
    public void runTest1E() {
        // Given
        String[] input = """
#..#
.##.
.##.
#..#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("2", output);

    }

    @Test 
    public void runTest1F() {
        // Given
        String[] input = """
#...#
.....
..#.#
.....
#.#.#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("2", output);

    }

    @Test 
    public void runTest1G() {
        // Given
        String[] input = """
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("2", output);

    }

    @Test 
    public void runTest1H() {
        // Given
        String[] input = """
.##..
.##.#
.....
#.##.
..##.
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("2", output);

    }

    @Test 
    public void runTest1I() {
        // Given
        String[] input = """
#.#.#
.....
#.#.#
.....
#.#.#
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("5", output);

    }

    @Test 
    public void runTest1J() {
        // Given
        String[] input = """
#####
#####
#####
#####
#####
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("30", output);

    }

    // Part 2
    // @Test 
    // public void runTest2() {
    //     // Given
    //     String[] input = new String[0];

    //     // When
    //     this.solvePart2(input);

    //     // Then
    //     String output = this.getOutput();
    // }
}
