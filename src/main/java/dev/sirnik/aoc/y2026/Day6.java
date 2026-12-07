package dev.sirnik.aoc.y2026;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.GenericGrid;
import dev.sirnik.aoc.utils.GenericGrid.Coordinate;
import dev.sirnik.aoc.utils.GenericGrid.Direction;

public class Day6 extends Day {

    // Part 2 values
    private int targetID = 2026;
    private Map<Integer, Coordinate> coords = Map
        .of(
            1, new Coordinate(
                47,
                30
            ),
            2, new Coordinate(
                29,
                59
            ),
            3, new Coordinate(
                56,
                35
            )
        );

    public Day6() {
        super(6);
    }

    @Override
    public void solvePart1(String[] input) {
        Map<Integer, Node<Integer>> nodeMap = new HashMap<>();

        for (String s : input) {
            parseNodeString(s, nodeMap);
        }

        Set<Node<Integer>> corners = new HashSet<>();

        for (Node<Integer> n : nodeMap.values()) {
            if (n.adjacentNodes.size() == 2) {
                corners.add(n);

                if (corners.size() == 3) {
                    break;
                }
            }
        }

        List<Map<Node<Integer>, Integer>> distanceMaps = new ArrayList<>();

        for (Node<Integer> corner : corners) {
            distanceMaps.add(distanceMap(corner));
        }

        for (Map.Entry<Node<Integer>, Integer> node : distanceMaps
            .get(0)
            .entrySet()) {
            boolean sameDistOne = distanceMaps.get(1).get(node.getKey()) == node
                .getValue();
            boolean sameDistTwo = distanceMaps.get(2).get(node.getKey()) == node
                .getValue();

            if (sameDistOne && sameDistTwo) {
                System.out.println(node.getKey().val);
            }
        }
    }

    @Override
    public void solvePart2(String[] input) {
        Map<Integer, Node<Integer>> nodeMap = new HashMap<>();

        for (String s : input) {
            parseNodeString(s, nodeMap);
        }

        // System.out.println(nodeMap.get(1) + " " + nodeMap.get(2) + " " +
        // nodeMap.get(3));

        GenericGrid<Node<Integer>> grid = new GenericGrid<>();

        // This won't be null
        Node<Integer> bottomLeft = null;
        for (Node<Integer> n : nodeMap.values()) {
            if (n.adjacentNodes.size() == 2) {
                bottomLeft = n;
                break;
            }
        }

        // Populate grid
        grid.insert(bottomLeft, 0, 0);

        Node<Integer> bottomRight = populateRow(bottomLeft, grid, 1, 0, true);
        Node<Integer> topRight = populateRow(bottomRight, grid, 0, 1, true);
        Node<Integer> topLeft = populateRow(topRight, grid, -1, 0, true);
        populateRow(topLeft, grid, 0, -1, true);

        for (int i = 1; i < grid.getCoordinate(topLeft).y(); i++) {
            populateRow(grid.get(0, i), grid, 1, 0, false);
        }

        // Parity
        flipForParity(nodeMap, grid);

        // Get relative
        Node<Integer> gridOne = nodeMap.get(1);
        Coordinate oneCoord = grid.getCoordinate(gridOne);

        int x = coords.get(1).x() - oneCoord.x();
        int y = coords.get(1).y() - oneCoord.y();

        Coordinate newTargetCoordinate = grid
            .getCoordinate(nodeMap.get(targetID))
            .addVector(x, y);

        System.out
            .println(newTargetCoordinate.x() + "," + newTargetCoordinate.y());
    }

    private void flipForParity(
        Map<Integer, Node<Integer>> nodeMap,
        GenericGrid<Node<Integer>> grid
    ) {
        Node<Integer> gridOne = nodeMap.get(1);
        Node<Integer> gridTwo = nodeMap.get(2);

        int[] magnitudeOneToTwo = coords.get(1).getDelta(coords.get(2));
        int[] magnitudeOneToTwoGrid = grid
            .getCoordinate(gridOne)
            .getDelta(grid.getCoordinate(gridTwo));

        while (Math.abs(magnitudeOneToTwo[0]) != Math
            .abs(magnitudeOneToTwoGrid[0])
            || Math.abs(magnitudeOneToTwo[1]) != Math
                .abs(magnitudeOneToTwoGrid[1])) {
            grid.rotate();
            magnitudeOneToTwoGrid = grid
                .getCoordinate(gridOne)
                .getDelta(grid.getCoordinate(gridTwo));
        }

        Direction[] oneToTwo = coords
            .get(1)
            .getRelativeDirection(coords.get(2));
        Direction[] gridOneToTwo = grid
            .getCoordinate(gridOne)
            .getRelativeDirection(grid.getCoordinate(gridTwo));

        if (oneToTwo[0] != gridOneToTwo[0]) {
            grid.flipHorizontal();
        }

        if (oneToTwo[1] != gridOneToTwo[1]) {
            grid.flipVertical();
        }
    }

    private Node<Integer> populateRow(
        Node<Integer> start,
        GenericGrid<Node<Integer>> grid,
        int dx,
        int dy,
        boolean ignoreNeighbourCount
    ) {
        int edgeCount = start.adjacentNodes.size();
        Node<Integer> runner = start;
        boolean found = true;

        Coordinate startCoordinate = grid.getCoordinate(start);
        int startX = startCoordinate.x();
        int startY = startCoordinate.y();

        while (found) {
            found = false;
            grid.insert(runner, startX, startY);
            startX += dx;
            startY += dy;

            for (Node<Integer> n : runner.adjacentNodes) {
                boolean passesNeighbourCheck = ignoreNeighbourCount
                    || (n.adjacentNodes.contains(grid.get(startX, startY - 1)));
                if (n.adjacentNodes.size() == edgeCount + 1
                    && grid.getCoordinate(n) == null && passesNeighbourCheck) {
                    runner = n;
                    found = true;
                    break;
                } else if (n.adjacentNodes.size() == edgeCount
                    && grid.getCoordinate(n) == null) {
                    grid.insert(n, startX, startY);
                    return n;
                }
            }
        }

        return null;
    }

    private Map<Node<Integer>, Integer> distanceMap(Node<Integer> startNode) {
        Map<Node<Integer>, Integer> map = new HashMap<>();
        Queue<Node<Integer>> queue = new LinkedList<>();
        int dist = 0;

        queue.offer(startNode);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                Node<Integer> node = queue.poll();

                if (!map.containsKey(node)) {
                    map.put(node, dist);

                    for (Node<Integer> n : node.adjacentNodes) {
                        queue.offer(n);
                    }
                }
            }

            ++dist;
        }

        return map;
    }

    private Node<Integer> parseNodeString(
        String in,
        Map<Integer, Node<Integer>> existingNodes
    ) {
        int dashIdx = in.indexOf("-");
        int lightId = Integer.parseInt(in.substring(0, dashIdx));

        Node<Integer> node = existingNodes
            .computeIfAbsent(lightId, val -> new Node<>(lightId));

        for (String s : in.substring(dashIdx + 1).split(",")) {
            int otherId = Integer.parseInt(s);
            Node<Integer> partner = existingNodes
                .computeIfAbsent(otherId, val -> new Node<>(otherId));

            partner.adjacentNodes.add(node);
            node.adjacentNodes.add(partner);
        }

        return node;
    }

    static class Node<T> {
        T val;
        Set<Node<T>> adjacentNodes;

        Node(T val) {
            this.val = val;
            adjacentNodes = new HashSet<>();
        }

        @Override
        public int hashCode() {
            return Objects.hash(val);
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Node<?> other)) {
                return false;
            }

            return Objects.equals(this.val, other.val);
        }

        @Override
        public String toString() {
            return String.valueOf(this.val);
        }
    }
}
