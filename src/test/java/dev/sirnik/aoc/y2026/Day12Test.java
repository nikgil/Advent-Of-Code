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
        return Stream
            .of(
                new TestPair(
                    """
                        Room "T":

                        92tt9
                        2929t
                        TTt2T
                        ttt29
                        99t9t

                        ##.##
                        ##..#
                        ..#..
                        #...#
                        ##.##


                        Room "t":

                        t9tt9
                        9t2tt
                        t9t9t
                        tt22t
                        9tt29

                        ##.##
                        ##..#
                        ..#..
                        #..##
                        ##.##


                        Room "9":

                        92229
                        ttt9t
                        t2ttt
                        t9t29
                        9tt9t

                        ##.##
                        ###.#
                        ..#..
                        #.###
                        ##.##


                        Room "2":

                        92299
                        222t2
                        222t2
                        9t222
                        29229

                        ##.##
                        #..##
                        ..#..
                        ##..#
                        ##.##""",
                    "19472200"
                )
            );
    }

    @Override
    public Stream<TestPair> testCasesForPart2() {
        return Stream
            .of(
                // new TestPair("prompt", "answer")
            );
    }
}
