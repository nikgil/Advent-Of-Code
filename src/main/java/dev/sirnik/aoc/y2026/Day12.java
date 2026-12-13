package dev.sirnik.aoc.y2026;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Coordinate;
import dev.sirnik.aoc.utils.grid.Direction;

public class Day12 extends Day {

    public Day12() {
        super(12);
    }

    @Override
    public void solvePart1(String[] input) {
        Map<Character, RecursiveRoom> map = createMap(input);

        System.out.println(map);
    }

    @Override
    public void solvePart2(String[] input) {
        // TODO
    }

    private Map<Character, RecursiveRoom> createMap(String[] input) {
        Pattern p = Pattern.compile("Room \"(?<roomname>\\w+)\":");
        Map<Character, RecursiveRoom> map = new HashMap<>();
        int mapLength = getMapLength(input);
        int idx = 0;

        while (idx < input.length) {
            // Line 1 = room name
            Matcher m = p.matcher(input[idx]);
            if (!m.matches()) {
                // not doing exceptions to preserve sanity
                System.out.println("This ain't right");
                continue;
            }
            char roomName = m.group("roomname").charAt(0);

            // Line 2 = skip (add 1 extra for room name)
            idx += 2;

            // Line 3 - n = recursive map
            String[] recursiveMap = new String[mapLength];

            for (int i = 0; i < mapLength; i++) {
                recursiveMap[i] = input[idx];
                idx++;
            }

            // Line (n+1) = skip
            idx++;

            // Line (n+2) - (n+2+n) = mundane map
            String[] mundaneMap = new String[mapLength];

            for (int i = 0; i < mapLength; i++) {
                mundaneMap[i] = input[idx];
                idx++;
            }

            // Line (2n + 4) = skip
            idx += 2;

            map
                .put(
                    roomName, new RecursiveRoom(
                        recursiveMap,
                        mundaneMap,
                        roomName
                    )
                );
        }

        return map;
    }

    private int getMapLength(String[] arr) {
        int startIdx = 0;

        while (startIdx < arr.length && (arr[startIdx].isEmpty()
            || arr[startIdx].charAt(0) != '#')) {
            startIdx++;
        }

        int idx = startIdx;

        while (idx < arr.length && !arr[idx].isEmpty()) {
            idx++;
        }

        return idx - startIdx;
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

            populateDistances();
        }

        public void populateDistances() {
            int mid = mundaneRoom.length / 2;

            Coordinate[] edges = new Coordinate[] {
                new Coordinate(
                    mid,
                    0
                ),
                new Coordinate(
                    0,
                    mid
                ),
                new Coordinate(
                    mid,
                    mundaneRoom.length - 1
                ),
                new Coordinate(
                    mundaneRoom.length - 1,
                    mid
                ),
            };

            for (Coordinate edge : edges) {
                int len = 0;
                Direction applicableEdge = getApplicableEdge(edge);

                distances.computeIfAbsent(applicableEdge, k -> new HashMap<>());
                Set<Coordinate> visited = new HashSet<>();
                Queue<Coordinate> toVisit = new LinkedList<>();
                toVisit.offer(edge);

                while (!toVisit.isEmpty()) {
                    int currentSize = toVisit.size();

                    for (int i = 0; i < currentSize; i++) {
                        Coordinate c = toVisit.poll();
                        visited.add(c);

                        Direction edgeLoc = getApplicableEdge(c);

                        if (applicableEdge != edgeLoc
                            && edgeLoc != Direction.NO_MOVE
                            && !distances
                                .get(applicableEdge)
                                .containsKey(edgeLoc)) {
                            distances.get(applicableEdge).put(edgeLoc, len);
                        }

                        for (Direction dir : Direction.values()) {
                            int[] vector = Direction.directionTo2DVector(dir);
                            Coordinate next = c
                                .relativeCoordinate(vector[0], vector[1]);

                            if (canVisit(next, visited)) {
                                toVisit.offer(next);
                            }
                        }
                    }

                    ++len;
                }
            }
        }

        private boolean canVisit(
            Coordinate c,
            Set<Coordinate> visited
        ) {
            if (visited.contains(c)) {
                return false;
            }

            if (c.x() < 0 || c.x() >= mundaneRoom.length) {
                return false;
            }

            if (c.y() < 0
                || c.y() >= mundaneRoom.length) {
                return false;
            }

            return mundaneRoom[c.y()][c.x()] == '.';
        }

        private Direction getApplicableEdge(Coordinate c) {
            if (c.x() == 0) {
                return Direction.LEFT;
            }

            if (c.x() == mundaneRoom.length - 1) {
                return Direction.RIGHT;
            }

            if (c.y() == 0) {
                return Direction.UP;
            }

            if (c.y() == mundaneRoom.length - 1) {
                return Direction.DOWN;
            }

            return Direction.NO_MOVE;
        }
    }
}
