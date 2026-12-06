package dev.sirnik.aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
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
        outContent.reset();
        errContent.reset();

        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @ParameterizedTest(allowZeroInvocations = true)
    @MethodSource("testCasesForPart1")
    void testPart1(TestPair testPair) {
        day.solvePart1(testPair.inputAsArray());

        assertEquals(testPair.targetOutput(), this.getOutput());
    }

    @ParameterizedTest(allowZeroInvocations = true)
    @MethodSource("testCasesForPart2")
    void testPart2(TestPair testPair) {
        day.solvePart2(testPair.inputAsArray());

        assertEquals(testPair.targetOutput(), this.getOutput());
    }

    private String getOutput() {
        return outContent.toString().trim();
    }

    public Day getDay() {
        return day;
    }

    public abstract Stream<TestPair> testCasesForPart1();

    public abstract Stream<TestPair> testCasesForPart2();
}
