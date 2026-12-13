package dev.sirnik.aoc.y2026;

import java.util.HashMap;
import java.util.Map;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Direction;

public class Day12 extends Day {

    public Day12() {
        super(12);
    }

    @Override
    public void solvePart1(String[] input) {
        // TODO
    }

    @Override
    public void solvePart2(String[] input) {
        // TODO
    }

    private static class RecursiveRoom {
        private char[][] recurseRooms;
        private char[][] mundaneRoom;
        private Map<Direction, Map<Direction, Integer>> distances;
        private char roomName;

        RecursiveRoom(
            String[] recurseRooms,
            String[] mundaneRoom,
            char name
        ) {
            this.roomName = name;
            this.distances = new HashMap<>();
            // this is fine since it's a square
            this.mundaneRoom = new char[mundaneRoom.length][mundaneRoom.length];
            this.recurseRooms = new char[recurseRooms.length][recurseRooms.length];

            // doing this once since recurseRooms and mundaneRooms are same
            // length
            for (int i = 0; i < mundaneRoom.length; i++) {
                for (int j = 0; j < mundaneRoom[i].length(); j++) {
                    this.mundaneRoom[i][j] = mundaneRoom[i].charAt(j);
                    this.recurseRooms[i][j] = recurseRooms[i].charAt(j);
                }
            }
        }
    }
}
