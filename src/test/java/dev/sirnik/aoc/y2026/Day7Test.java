package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day7Test extends DayTest {

    public Day7Test() {
        super(new Day7());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream
            .of(
                new TestPair(
                    """
                        A is at 10606,13707
                        B is +17,-161 from A
                        C is -91,+60 from D
                        E is at 10379,13888
                        G is +0,-0 from H
                        SHOVEL is between F and C
                        F is at 9960,13817
                        D is between E and B""",
                    "10185,13797"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream
            .of(
                // there isn't one :(
            );
    }
}
