package dev.sirnik.aoc.y2026;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import dev.sirnik.aoc.DayTest;

public class Day2Test extends DayTest {

    public Day2Test() {
        super(new Day2());
    }
    
    @Test 
    public void runTest1A() {
        // Given
        String[] input = new String[]{"obbvb"};

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("16", output);
    }

     @Test 
    public void runTest1B() {
        // Given
        String[] input = new String[]{"roygbv"};

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("11", output);
    }

     @Test 
    public void runTest1C() {
        // Given
        String[] input = new String[]{"vbgyor"};

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("30", output);
    }

     @Test 
    public void runTest1D() {
        // Given
        String[] input = new String[]{"vvvvvv"};

        // When
        this.solvePart1(input);

        // Then
        String output = this.getOutput();
        assertEquals("35", output);
    }

    @Test 
    public void runTest2A() {
        // Given
        String[] input = new String[]{"rybryb"};

        // When
        this.solvePart2(input);

        // Then
        String output = this.getOutput();
        assertEquals("32", output);
    }

    @Test 
    public void runTest2B() {
        // Given
        String[] input = new String[]{"vrvbvg"};

        // When
        this.solvePart2(input);

        // Then
        String output = this.getOutput();
        assertEquals("33", output);
    }

    @Test 
    public void runTest2C() {
        // Given
        String[] input = new String[]{"groovyyoyo"};

        // When
        this.solvePart2(input);

        // Then
        String output = this.getOutput();
        assertEquals("55", output);
    }

    @Test 
    public void runTest2D() {
        // Given
        String[] input = new String[]{"roygbvroygbvroygbv"};

        // When
        this.solvePart2(input);

        // Then
        String output = this.getOutput();
        assertEquals("103", output);
    }
}
