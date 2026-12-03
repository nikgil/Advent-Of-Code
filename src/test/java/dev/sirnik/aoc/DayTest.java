package dev.sirnik.aoc;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public abstract class DayTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;
    private final Day day;

    public DayTest(Day day) {
        this.day = day;
    }

    @BeforeEach 
    public void setup() {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
    }

    @AfterEach 
    public void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    public void solvePart1(String[] input) {
        day.solvePart1(input);
    }

    public void solvePart2(String[] input) {
        day.solvePart2(input);
    }

    public String getOutput() {
        return outContent.toString().trim();
    }
}
