package dev.sirnik.aoc.y2026;

import java.util.stream.Stream;

import dev.sirnik.aoc.DayTest;
import dev.sirnik.aoc.TestPair;

public class Day3Test extends DayTest {

    public Day3Test() {
        super(new Day3());
    }

    @Override
    public Stream<TestPair> testCasesForPart1() {
        return Stream.of(
                new TestPair(
                        """
                                #...#
                                .....
                                .....
                                .....
                                #...#
                                        """,
                        "1"),
                new TestPair(
                        """
                                .#..#
                                .....
                                .....
                                .#..#
                                .....
                                        """,
                        "1"),
                new TestPair(
                        """
                                .....
                                .....
                                .##..
                                .##..
                                .....
                                        """,
                        "1"),
                new TestPair(
                        """
                                #.###
                                .##.#
                                ##.##
                                .#.#.
                                .##.#
                                        """,
                        "1"),
                new TestPair(
                        """
                                #..#
                                .##.
                                .##.
                                #..#
                                        """,
                        "2"),
                new TestPair(
                        """
                                #...#
                                .....
                                ..#.#
                                .....
                                #.#.#
                                        """,
                        "2"),
                new TestPair(
                        """
                                #...#..
                                .......
                                ..#...#
                                .......
                                #...#..
                                .......
                                ..#...#
                                        """,
                        "2"),
                new TestPair(
                        """
                                .##..
                                .##.#
                                .....
                                #.##.
                                ..##.
                                        """,
                        "2"),
                new TestPair(
                        """
                                #.#.#
                                .....
                                #.#.#
                                .....
                                #.#.#
                                        """,
                        "5"),
                new TestPair(
                        """
                                #####
                                #####
                                #####
                                #####
                                #####
                                        """,
                        "30"));
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream.of(
                new TestPair(
                        """
                                #...#
                                .....
                                .....
                                .....
                                #...#
                                """,
                        "1"),
                new TestPair(
                        """
                                .#...
                                ....#
                                .....
                                #....
                                ...#.
                                """,
                        "1"),
                new TestPair(
                        """
                                ..#..
                                .....
                                #...#
                                .....
                                ..#..
                                """,
                        "1"),
                new TestPair(
                        """
                                ....#..
                                .......
                                #......
                                .......
                                ......#
                                .......
                                ..#....
                                """,
                        "1"),
                new TestPair(
                        """
                                #..#..#
                                .......
                                .......
                                #..#..#
                                .......
                                .......
                                #..#..#
                                """,
                        "6"),
                new TestPair(
                        """
                                ..#....
                                ....#..
                                .#....#
                                ...#...
                                #....#.
                                ..#....
                                ....#..
                                """,
                        "6"),
                new TestPair(
                        """
                                #.###
                                .##.#
                                ##.##
                                .#.#.
                                .##.#
                                """,
                        "5"),
                new TestPair(
                        """
                                #######
                                #######
                                #######
                                #######
                                #######
                                #######
                                #######
                                """,
                        "196"));
    }
}
