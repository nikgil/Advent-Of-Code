package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day4Test extends DayTest {

    public Day4Test() {
        super(new Day4());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(
                new TestPair("""
                        rgbrgbrgbr
                        ?rv
                        o??v???y
                        ??bg?v??
                        ??b?????
                        ???
                        """, "16"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
                new TestPair("""
                        rro??
                        ?g
                        ?g???
                        ??r?????
                        ??g?
                        ??
                        yy?v?o
                        ???v
                        b?g??
                        ?y??v?or
                        ????r?o
                        ??
                        ?????
                        ?r??v?r
                        """, "16"));
    }
}
