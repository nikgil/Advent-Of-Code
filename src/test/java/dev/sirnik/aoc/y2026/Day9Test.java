package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day9Test extends DayTest {

    public Day9Test() {
        super(new Day9());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream
            .of(
                new TestPair(
                    """
                        F-7
                        |#|
                        L-J""",
                    "50104"
                ),
                new TestPair(
                    """
                        ..........
                        .|.F..|...
                        ..|....-..
                        ...L.F-..J
                        L...#...-.
                        .....-...|
                        ..7#L..|..
                        |.........
                        ..||..-.-.
                        ..........""",
                    "1853455"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream
            .of(
                new TestPair(
                    """
                        ...#..
                        ......
                        F...F.
                        L..7..
                        ......
                        ...#..""",
                    "662985"
                ),
                new TestPair(
                    """
                        ..........
                        .|.F..|...
                        ..|....-..
                        ...L.F-..J
                        L...#...-.
                        .....-...|
                        ..7#L..|..
                        |.........
                        ..||..-.-.
                        ..........""",
                    "2663193"
                )
            );
    }
}
