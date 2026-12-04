package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day2Test extends DayTest {

    public Day2Test() {
        super(new Day2());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(
                new TestPair("obbvb", "16"),
                new TestPair("roygbv", "11"),
                new TestPair("vbgyor", "30"),
                new TestPair("vvvvvv", "35"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
                new TestPair("rybryb", "32"),
                new TestPair("vrvbvg", "33"),
                new TestPair("groovyyoyo", "55"),
                new TestPair("roygbvroygbvroygbv", "103"));
    }
}
