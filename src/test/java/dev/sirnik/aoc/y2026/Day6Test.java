package dev.sirnik.aoc.y2026;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;
import dev.sirnik.aoc.utils.grid.Coordinate;

public class Day6Test extends DayTest {

    public Day6Test() {
        super(new Day6());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream
            .of(
                new TestPair(
                    """
                        7-8
                        6-9,8
                        1-4,6
                        5-7,6,2
                        9-2,4
                        3-1
                        8-3
                        """,
                    "6"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        try {
            Field targetID = Day6.class.getDeclaredField("targetID");

            targetID.setAccessible(true);
            targetID.set(this.getDay(), 7);

            Field coords = Day6.class.getDeclaredField("coords");
            coords.setAccessible(true);
            coords
                .set(
                    this.getDay(), Map
                        .of(
                            1, new Coordinate(
                                11,
                                20
                            ),
                            2, new Coordinate(
                                10,
                                22
                            ),
                            3, new Coordinate(
                                12,
                                20
                            )
                        )
                );
        } catch (NoSuchFieldException | SecurityException
            | IllegalAccessException e) {
        }

        return Stream
            .of(
                new TestPair(
                    """
                        7-8
                        6-9,8
                        1-4,6
                        5-7,6,2
                        9-2,4
                        3-1
                        8-3
                        """,
                    "12,22"
                )
            );
    }
}
