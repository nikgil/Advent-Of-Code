package dev.sirnik.aoc.y2025;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import dev.sirnik.aoc.DayTest;

public class Day1Test extends DayTest {

    public Day1Test() {
        super(new Day1());
    }
    
    @Test 
    public void runTest1() {
        // Given
        String[] input = """
L68
L30
R48
L5
R60
L55
L1
L99
R14
L82
        """.split("\n");

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("3", output);
    }

    @Test 
    public void runTest2() {
        // Given
        String[] input = """
L68
L30
R48
L5
R60
L55
L1
L99
R14
L82
        """.split("\n");

        // When
        this.solvePart2(input);

        // Then
        String output = this.getOutput();
        assertEquals("6", output);
    }
}
