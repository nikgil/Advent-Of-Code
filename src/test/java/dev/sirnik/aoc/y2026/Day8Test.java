package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day8Test extends DayTest {

    public Day8Test() {
        super(new Day8());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream
            .of(
                new TestPair(
                    """
                        Seed: abcde
                        Password start: 60
                        Password length: 8""",
                    "dceacbed"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream
            .of(
                new TestPair(
                    """
                        Seed: abcde
                        Password start: 60
                        Password length: 8""",
                    "edebcaac"
                )
            );
    }
}
