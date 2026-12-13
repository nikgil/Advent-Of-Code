package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day12Test extends DayTest {

    public Day12Test() {
        super(new Day12());
    }
    
    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(
            new TestPair("prompt", "answer")
        );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
            // new TestPair("prompt", "answer")
        );
    }
}
