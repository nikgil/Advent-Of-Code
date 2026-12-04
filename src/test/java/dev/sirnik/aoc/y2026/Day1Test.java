package dev.sirnik.aoc.y2026;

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
                                """,
                "186276"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(new TestPair(
                """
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
                                """,
                "193050"));
    }
}
