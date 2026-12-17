package dev.sirnik.aoc.y2026;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.grid.Coordinate;
import dev.sirnik.aoc.utils.grid.Direction;

public class Day12 extends Day {

    private static final char ROOT_ROOM = 'T';
    private static final int EXPANSIONS = 8;

    public Day12() {
        super(12);
    }

    @Override
    public void solvePart1(String[] input) {
        Map<Character, RecursiveRoom> rooms = createMap(input);

        // Level 0: every room as a plain mundane room
        Map<Character, Map<Direction, Map<Direction, Long>>> tables = baseZeroTables(
            rooms
        );

        for (int i = 0; i < EXPANSIONS; i++) {
            tables = nextLevel(rooms, tables);
        }

        System.out
            .println(
                shortestAcrossGrid(rooms.get(ROOT_ROOM).recurseRooms, tables)
            );
    }

    @Override
    public void solvePart2(String[] input) {
        // there is no part here :)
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

    private Map<Character, Map<Direction, Map<Direction, Long>>> baseZeroTables(
        Map<Character, RecursiveRoom> rooms
    ) {
        Map<Character, Map<Direction, Map<Direction, Long>>> tables = new HashMap<>();

        for (Map.Entry<Character, RecursiveRoom> room : rooms.entrySet()) {
            tables.put(room.getKey(), room.getValue().distancesAtBaseZero);
        }

        return tables;
    }

    private Map<Character, Map<Direction, Map<Direction, Long>>> nextLevel(
        Map<Character, RecursiveRoom> rooms,
        Map<Character, Map<Direction, Map<Direction, Long>>> tables
    ) {
        Map<Character, Map<Direction, Map<Direction, Long>>> next = new HashMap<>();

        for (Map.Entry<Character, RecursiveRoom> room : rooms.entrySet()) {
            char[][] names = room.getValue().recurseRooms;
            int middle = names.length / 2;
            Map<Direction, Map<Direction, Long>> table = new HashMap<>();

            for (Direction side : SIDES) {
                table.put(side, new HashMap<>());
            }

            for (Map.Entry<Opening, Map<Opening, Long>> from : openingDistances(
                names, tables
            ).entrySet()) {
                for (Map.Entry<Opening, Long> to : from.getValue().entrySet()) {
                    if (from.getKey().equals(to.getKey())) {
                        continue;
                    }

                    if (from.getKey().pos() != middle
                        || to.getKey().pos() != middle) {
                        throw new IllegalStateException(
                            "Room " + room.getKey() + ": " + from.getKey()
                                + " connects to " + to.getKey()
                                + ", so a 4x4 table is not enough"
                        );
                    }

                    table
                        .get(from.getKey().side())
                        .put(to.getKey().side(), to.getValue());
                }
            }

            next.put(room.getKey(), table);
        }

        return next;
    }

    private long shortestAcrossGrid(
        char[][] names,
        Map<Character, Map<Direction, Map<Direction, Long>>> tables
    ) {
        int n = names.length;
        List<Node> starts = new ArrayList<>();

        for (int pos = 0; pos < n; pos++) {
            starts
                .add(
                    openingToNode(
                        new Opening(
                            Direction.LEFT,
                            pos
                        ), n
                    )
                );
        }

        Map<Node, Long> best = distancesFrom(starts, names, tables);
        long answer = -1;

        for (int pos = 0; pos < n; pos++) {
            Long dist = best
                .get(
                    openingToNode(
                        new Opening(
                            Direction.RIGHT,
                            pos
                        ), n
                    )
                );

            if (dist != null && (answer < 0 || dist < answer)) {
                answer = dist;
            }
        }

        return answer;
    }

    private Map<Opening, Map<Opening, Long>> openingDistances(
        char[][] names,
        Map<Character, Map<Direction, Map<Direction, Long>>> tables
    ) {
        int n = names.length;
        Map<Opening, Map<Opening, Long>> table = new HashMap<>();

        for (Direction side : SIDES) {
            for (int pos = 0; pos < n; pos++) {
                Opening from = new Opening(
                    side,
                    pos
                );
                Map<Node, Long> best = distancesFrom(
                    List.of(openingToNode(from, n)), names, tables
                );
                Map<Opening, Long> reachable = new HashMap<>();

                for (Map.Entry<Node, Long> entry : best.entrySet()) {
                    Opening to = nodeToOpening(entry.getKey(), n);

                    if (to != null) {
                        reachable.put(to, entry.getValue());
                    }
                }

                table.put(from, reachable);
            }
        }

        return table;
    }

    private Map<Node, Long> distancesFrom(
        List<Node> starts,
        char[][] names,
        Map<Character, Map<Direction, Map<Direction, Long>>> tables
    ) {
        int n = names.length;
        Map<Node, Long> best = new HashMap<>();
        PriorityQueue<NodeAtDistance> queue = new PriorityQueue<>(
            Comparator.comparingLong(NodeAtDistance::dist)
        );

        for (Node start : starts) {
            best.put(start, 0L);
            queue
                .offer(
                    new NodeAtDistance(
                        start,
                        0L
                    )
                );
        }

        while (!queue.isEmpty()) {
            NodeAtDistance current = queue.poll();
            Node node = current.node();
            long dist = current.dist();

            if (dist > best.get(node)) {
                continue;
            }

            for (Map.Entry<Direction, Long> exit : tables
                .get(names[node.row()][node.col()])
                .get(node.door())
                .entrySet()) {
                relax(
                    new Node(
                        node.row(),
                        node.col(),
                        exit.getKey()
                    ),
                    dist + exit.getValue(),
                    best,
                    queue
                );
            }

            int[] vector = Direction.directionTo2DVector(node.door());
            int nextRow = node.row() + vector[1];
            int nextCol = node.col() + vector[0];

            if (nextRow >= 0 && nextRow < n && nextCol >= 0 && nextCol < n) {
                relax(
                    new Node(
                        nextRow,
                        nextCol,
                        Direction.getOppositeDirection(node.door())
                    ),
                    dist + 1,
                    best,
                    queue
                );
            }
        }

        return best;
    }

    private void relax(
        Node node,
        long dist,
        Map<Node, Long> best,
        PriorityQueue<NodeAtDistance> queue
    ) {
        if (dist < best.getOrDefault(node, Long.MAX_VALUE)) {
            best.put(node, dist);
            queue
                .offer(
                    new NodeAtDistance(
                        node,
                        dist
                    )
                );
        }
    }

    private Node openingToNode(
        Opening opening,
        int n
    ) {
        return switch (opening.side()) {
            case LEFT -> new Node(
                opening.pos(),
                0,
                Direction.LEFT
            );
            case RIGHT -> new Node(
                opening.pos(),
                n - 1,
                Direction.RIGHT
            );
            case DOWN -> new Node(
                0,
                opening.pos(),
                Direction.DOWN
            );
            case UP -> new Node(
                n - 1,
                opening.pos(),
                Direction.UP
            );
            default -> throw new IllegalArgumentException(
                "No such side: " + opening.side()
            );
        };
    }

    private Opening nodeToOpening(
        Node node,
        int n
    ) {
        return switch (node.door()) {
            case LEFT -> node.col() == 0
                ? new Opening(
                    Direction.LEFT,
                    node.row()
                )
                : null;
            case RIGHT -> node.col() == n - 1
                ? new Opening(
                    Direction.RIGHT,
                    node.row()
                )
                : null;
            case DOWN -> node.row() == 0
                ? new Opening(
                    Direction.DOWN,
                    node.col()
                )
                : null;
            case UP -> node.row() == n - 1
                ? new Opening(
                    Direction.UP,
                    node.col()
                )
                : null;
            default -> null;
        };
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
        private Map<Direction, Map<Direction, Long>> distancesAtBaseZero;
        private Map<Direction, Map<Direction, Long>> distancesAtBaseOne;
        private char roomName;

        RecursiveRoom(
            String[] recurseRooms,
            String[] mundaneRoom,
            char name
        ) {
            this.roomName = name;
            this.distancesAtBaseZero = new HashMap<>();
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

            bfsForBaseZero();
        }

        private void bfsForBaseZero() {
            int middle = mundaneRoom.length / 2;
            int end = mundaneRoom.length - 1;

            List<CoordinateWithEdgeDirection> startLocations = List
                .of(
                    new CoordinateWithEdgeDirection(
                        new Coordinate(
                            0,
                            middle
                        ),
                        Direction.LEFT
                    ),
                    new CoordinateWithEdgeDirection(
                        new Coordinate(
                            middle,
                            0
                        ),
                        Direction.DOWN
                    ),
                    new CoordinateWithEdgeDirection(
                        new Coordinate(
                            end,
                            middle
                        ),
                        Direction.RIGHT
                    ),
                    new CoordinateWithEdgeDirection(
                        new Coordinate(
                            middle,
                            end
                        ),
                        Direction.UP
                    )
                );

            distancesAtBaseZero.put(Direction.UP, new HashMap<>());
            distancesAtBaseZero.put(Direction.DOWN, new HashMap<>());
            distancesAtBaseZero.put(Direction.LEFT, new HashMap<>());
            distancesAtBaseZero.put(Direction.RIGHT, new HashMap<>());

            for (CoordinateWithEdgeDirection startLoc : startLocations) {
                long len = 0L;
                Set<Coordinate> visited = new HashSet<>();
                Queue<Coordinate> frontier = new LinkedList<>();
                frontier.offer(startLoc.c());
                visited.add(startLoc.c());

                while (!frontier.isEmpty()) {
                    int local = frontier.size();

                    for (int i = 0; i < local; i++) {
                        Coordinate c = frontier.poll();

                        if (getDirectionForLocation(
                            c.y(), c.x()
                        ) != Direction.NO_MOVE) {
                            distancesAtBaseZero
                                .get(startLoc.d())
                                .put(
                                    getDirectionForLocation(
                                        c.y(), c.x()
                                    ), len
                                );
                        }

                        for (Direction d : Direction.values()) {
                            if (d == Direction.NO_MOVE) {
                                continue;
                            }

                            int[] relative = Direction.directionTo2DVector(d);
                            Coordinate next = c
                                .relativeCoordinate(relative[0], relative[1]);

                            if (canMoveToLocation(next) && visited.add(next)) {
                                frontier.offer(next);
                            }
                        }
                    }

                    ++len;
                }
            }
        }

        private boolean canMoveToLocation(Coordinate c) {
            if (c.x() < 0 || c.y() < 0) {
                return false;
            }

            if (c.x() >= mundaneRoom.length || c.y() >= mundaneRoom.length) {
                return false;
            }

            return mundaneRoom[c.y()][c.x()] == '.';
        }

        private Direction getDirectionForLocation(
            int r,
            int c
        ) {
            if (r == 0) {
                return Direction.DOWN;
            }

            if (c == 0) {
                return Direction.LEFT;
            }

            if (r == mundaneRoom.length - 1) {
                return Direction.UP;
            }

            // They are squares so this is fine
            if (c == mundaneRoom.length - 1) {
                return Direction.RIGHT;
            }

            return Direction.NO_MOVE;
        }
    }

    private static final List<Direction> SIDES = List
        .of(Direction.LEFT, Direction.RIGHT, Direction.UP, Direction.DOWN);

    private record Opening(
        Direction side,
        int pos
    ) {
    }

    private record Node(
        int row,
        int col,
        Direction door
    ) {
    }

    private record NodeAtDistance(
        Node node,
        long dist
    ) {
    }

    private record CoordinateWithEdgeDirection(
        Coordinate c,
        Direction d
    ) {
    }
}
