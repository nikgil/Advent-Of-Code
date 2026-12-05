package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day5Test extends DayTest {

    public Day5Test() {
        super(new Day5());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(
                new TestPair("[9] [*9] [/2] [1->9] [oct] [bksp]", "4268"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
                new TestPair("[9] [*9] [/2] [1->9] [oct] [bksp]", "35332647"));
    }
}
