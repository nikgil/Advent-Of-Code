package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day11Test extends DayTest {

    public Day11Test() {
        super(new Day11());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream
            .of(
                new TestPair(
                    """
                        acc = acc + 48 if acc < 460
                        acc = 1538 - acc
                        acc = 2109 - acc if acc > 1055
                        acc = acc + 513
                        acc = acc + -8 if acc > 1554
                        acc = 3937 - acc
                        acc = 4773 - acc if acc > 2385
                        acc = acc + 1 if acc > 2380
                        acc = 4765 - acc if acc < 2382
                        acc = acc + -1 if acc < 2384
                        acc = 4769 - acc if acc < 2385
                        acc = acc + -359""",
                    "3545"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream
            .of(
                new TestPair(
                    """
                        acc = acc + 1 if acc < 2547
                        acc = 4626 - acc
                        acc = acc + -53""",
                    "2"
                ),
                new TestPair(
                    """
                        acc = acc + 48 if acc < 460
                        acc = 1538 - acc
                        acc = 2109 - acc if acc > 1055
                        acc = acc + 513
                        acc = acc + -8 if acc > 1554
                        acc = 3937 - acc
                        acc = 4773 - acc if acc > 2385
                        acc = acc + 1 if acc > 2380
                        acc = 4765 - acc if acc < 2382
                        acc = acc + -1 if acc < 2384
                        acc = 4769 - acc if acc < 2385
                        acc = acc + -359""",
                    "40"
                )
            );
    }
}
