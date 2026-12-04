package dev.sirnik.aoc.y2025;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day1Test extends DayTest {

    public Day1Test() {
        super(new Day1());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(new TestPair(
                """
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
                                """,
                "3"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(new TestPair(
                """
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
                                """,
                "6"));
    }
}
