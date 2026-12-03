package dev.sirnik.aoc.y2026;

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
        String input = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
        """;

        String[] arr = input.split("\n");

        // When
        this.solvePart1(arr);

        // Then
        String output = this.getOutput();
        assertEquals("186276" + System.lineSeparator(), output);
    }

    @Test 
    public void runTest2() {
        // Given
        String input = """
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
        """;

        String[] arr = input.split("\n");

        // When
        this.solvePart2(arr);

        // Then
        String output = this.getOutput();
        assertEquals("193050" + System.lineSeparator(), output);
    }
}
