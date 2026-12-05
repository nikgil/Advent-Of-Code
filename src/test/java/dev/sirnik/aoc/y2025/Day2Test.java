package dev.sirnik.aoc.y2025;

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
                new TestPair(
                        "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124",
                        "1227775554"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
                new TestPair(
                        "11-22,95-115,998-1012,1188511880-1188511890,222220-222224,1698522-1698528,446443-446449,38593856-38593862,565653-565659,824824821-824824827,2121212118-2121212124",
                        "4174379265"));
    }
}
