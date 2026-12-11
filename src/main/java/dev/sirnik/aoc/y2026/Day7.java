package dev.sirnik.aoc.y2026;

import java.util.Collections;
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
import dev.sirnik.aoc.utils.grid.SparseGrid;

public class Day7 extends Day {

    private static final Pattern absolute = Pattern
        .compile("(?<target>\\w+) is at (?<location>\\d+,\\d+)");
    private static final Pattern relative = Pattern
        .compile(
            "(?<target>\\w+) is (?<location>(-|\\+)\\d+,(-|\\+)\\d+) from (?<relative>\\w+)"
        );
    private static final Pattern between = Pattern
        .compile(
            "(?<target>\\w+) is between (?<relative1>\\w+) and (?<relative2>\\w+)"
        );

    public Day7() {
        super(7);
    }

    @Override
    public void solvePart1(String[] input) {
        SparseGrid<String> grid = new SparseGrid<>();

        Map<String, Set<String>> dependees = new HashMap<>();
        Map<String, Integer> dependants = new HashMap<>();
        Map<String, Set<Instruction>> instructions = new HashMap<>();
        Queue<Instruction> queue = new LinkedList<>();

        for (String s : input) {
            Matcher absMatcher = absolute.matcher(s);

            if (absMatcher.matches()) {
                String name = absMatcher.group("target");
                String[] locString = absMatcher.group("location").split(",");
                int x = Integer.parseInt(locString[0]);
                int y = Integer.parseInt(locString[1]);

                Instruction instruction = new Instruction(
                    name,
                    x,
                    y,
                    null,
                    null
                );

                dependees.computeIfAbsent(name, k -> new HashSet<>());
                dependants.computeIfAbsent(name, k -> 0);
                Set<Instruction> set = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                set.add(instruction);
                continue;
            }

            Matcher relMatcher = relative.matcher(s);

            if (relMatcher.matches()) {
                String name = relMatcher.group("target");
                String target = relMatcher.group("relative");
                String[] locString = relMatcher.group("location").split(",");
                int x = locString[0].startsWith("+")
                    ? Integer.parseInt(locString[0].substring(1))
                    : Integer.parseInt(locString[0]);

                int y = locString[1].startsWith("+")
                    ? Integer.parseInt(locString[1].substring(1))
                    : Integer.parseInt(locString[1]);

                Instruction instruction = new Instruction(
                    name,
                    x,
                    y,
                    target,
                    null
                );

                dependants.put(name, dependants.getOrDefault(name, 0) + 1);
                Set<String> set = dependees
                    .computeIfAbsent(target, k -> new HashSet<>());
                set.add(name);

                Set<Instruction> iSet = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                iSet.add(instruction);
                continue;
            }

            Matcher betMatcher = between.matcher(s);

            if (betMatcher.matches()) {
                String name = betMatcher.group("target");
                String target1 = betMatcher.group("relative1");
                String target2 = betMatcher.group("relative2");

                Instruction instruction = new Instruction(
                    name,
                    -1,
                    -1,
                    target1,
                    target2
                );

                dependants.put(name, dependants.getOrDefault(name, 0) + 2);

                Set<String> set1 = dependees
                    .computeIfAbsent(target1, k -> new HashSet<>());
                Set<String> set2 = dependees
                    .computeIfAbsent(target2, k -> new HashSet<>());

                set1.add(name);
                set2.add(name);
                Set<Instruction> set = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                set.add(instruction);
                continue;
            }

            // In theory should not hit this
        }

        for (Map.Entry<String, Integer> dependant : dependants.entrySet()) {
            if (dependant.getValue() == 0) {
                Set<Instruction> set = instructions.remove(dependant.getKey());

                for (Instruction i : set) {
                    queue.offer(i);
                }
            }
        }

        while (!queue.isEmpty()) {
            Instruction polled = queue.poll();
            polled.performAction(grid);

            for (String dependee : dependees
                .getOrDefault(polled.name(), Collections.emptySet())) {
                dependants.put(dependee, dependants.get(dependee) - 1);

                if (dependants.get(dependee) == 0) {
                    Set<Instruction> set = instructions.remove(dependee);

                    for (Instruction i : set) {
                        queue.offer(i);
                    }
                    dependants.remove(dependee);
                }
            }

            dependees.remove(polled.name());
        }

        System.out.println(grid.getCoordinate("SHOVEL"));
    }

    @Override
    public void solvePart2(String[] input) {
        Map<String, Coordinate> grid = new HashMap<>();

        Map<String, Set<String>> dependees = new HashMap<>();
        Map<String, Integer> dependants = new HashMap<>();
        Map<String, Set<Instruction>> instructions = new HashMap<>();
        Queue<Instruction> queue = new LinkedList<>();

        for (String s : input) {
            Matcher absMatcher = absolute.matcher(s);

            if (absMatcher.matches()) {
                String name = absMatcher.group("target");
                String[] locString = absMatcher.group("location").split(",");
                int x = Integer.parseInt(locString[0]);
                int y = Integer.parseInt(locString[1]);

                Instruction instruction = new Instruction(
                    name,
                    x,
                    y,
                    null,
                    null
                );

                dependees.computeIfAbsent(name, k -> new HashSet<>());
                dependants.computeIfAbsent(name, k -> 0);
                Set<Instruction> set = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                set.add(instruction);
                continue;
            }

            Matcher relMatcher = relative.matcher(s);

            if (relMatcher.matches()) {
                String name = relMatcher.group("target");
                String target = relMatcher.group("relative");
                String[] locString = relMatcher.group("location").split(",");
                int x = locString[0].startsWith("+")
                    ? Integer.parseInt(locString[0].substring(1))
                    : Integer.parseInt(locString[0]);

                int y = locString[1].startsWith("+")
                    ? Integer.parseInt(locString[1].substring(1))
                    : Integer.parseInt(locString[1]);

                Instruction instruction = new Instruction(
                    name,
                    x,
                    y,
                    target,
                    null
                );

                dependants.put(name, dependants.getOrDefault(name, 0) + 1);
                Set<String> set = dependees
                    .computeIfAbsent(target, k -> new HashSet<>());
                set.add(name);

                Set<Instruction> iSet = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                iSet.add(instruction);
                continue;
            }

            Matcher betMatcher = between.matcher(s);

            if (betMatcher.matches()) {
                String name = betMatcher.group("target");
                String target1 = betMatcher.group("relative1");
                String target2 = betMatcher.group("relative2");

                Instruction instruction = new Instruction(
                    name,
                    -1,
                    -1,
                    target1,
                    target2
                );

                dependants.put(name, dependants.getOrDefault(name, 0) + 2);

                Set<String> set1 = dependees
                    .computeIfAbsent(target1, k -> new HashSet<>());
                Set<String> set2 = dependees
                    .computeIfAbsent(target2, k -> new HashSet<>());

                set1.add(name);
                set2.add(name);
                Set<Instruction> set = instructions
                    .computeIfAbsent(name, k -> new HashSet<>());
                set.add(instruction);
                continue;
            }

            // In theory should not hit this
        }

        for (Map.Entry<String, Integer> dependant : dependants.entrySet()) {
            if (dependant.getValue() == 0) {
                Set<Instruction> set = instructions.remove(dependant.getKey());

                for (Instruction i : set) {
                    queue.offer(i);
                }
            }
        }

        while (!queue.isEmpty()) {
            Instruction polled = queue.poll();
            polled.performAction(grid);

            for (String dependee : dependees
                .getOrDefault(polled.name(), Collections.emptySet())) {
                dependants.put(dependee, dependants.get(dependee) - 1);

                if (dependants.get(dependee) == 0) {
                    Set<Instruction> set = instructions.remove(dependee);

                    for (Instruction i : set) {
                        queue.offer(i);
                    }
                    dependants.remove(dependee);
                }
            }

            dependees.remove(polled.name());
        }

        for (Set<Instruction> iSet : instructions.values()) {
            for (Instruction i : iSet) {
                queue.offer(i);
            }
        }

        boolean hasPerformedIteration = true;

        while (hasPerformedIteration) {
            hasPerformedIteration = false;
            int len = queue.size();

            for (int i = 0; i < len; i++) {
                Instruction instruction = queue.poll();

                if (instruction.performAction(grid)
                    || instruction.performInverse(grid)) {
                    hasPerformedIteration = true;
                } else {
                    queue.offer(instruction);
                }
            }
        }

        System.out.println(grid.get("X"));
    }

    private static record Instruction(
        String name,
        int x,
        int y,
        String relative1,
        String relative2
    ) {

        public boolean performAction(SparseGrid<String> grid) {
            if (relative1 == null && relative2 == null) {
                grid.insert(name, x, y);
                return true;
            }

            if (relative2 == null) {
                Coordinate c = grid.getCoordinate(relative1);
                if (c == null) {
                    return false;
                }
                Coordinate newCoordinate = c.relativeCoordinate(x, y);

                grid.insert(name, newCoordinate.x(), newCoordinate.y());
                return true;
            }

            Coordinate c1 = grid.getCoordinate(relative1);
            Coordinate c2 = grid.getCoordinate(relative2);

            if (c1 == null || c2 == null) {
                return false;
            }

            int[] dist = c1.getDistance(c2);

            Coordinate newCoordinate = c1
                .relativeCoordinate(dist[0] / 2, dist[1] / 2);
            grid.insert(name, newCoordinate.x(), newCoordinate.y());
            return true;
        }

        public boolean performAction(Map<String, Coordinate> grid) {
            if (relative1 == null && relative2 == null) {
                grid
                    .put(
                        name, new Coordinate(
                            x,
                            y
                        )
                    );
                return true;
            }

            if (relative2 == null) {
                Coordinate c = grid.get(relative1);
                if (c == null) {
                    return false;
                }
                Coordinate newCoordinate = c.relativeCoordinate(x, y);

                grid.put(name, newCoordinate);
                return true;
            }

            Coordinate c1 = grid.get(relative1);
            Coordinate c2 = grid.get(relative2);

            if (c1 == null || c2 == null) {
                return false;
            }

            int[] dist = c1.getDistance(c2);

            Coordinate newCoordinate = c1
                .relativeCoordinate(dist[0] / 2, dist[1] / 2);
            grid.put(name, newCoordinate);
            return true;
        }

        public boolean performInverse(Map<String, Coordinate> grid) {
            if (grid.get(name) == null) {
                return false;
            }

            if (relative1 == null) {
                return false;
            }

            if (relative2 == null) {
                if (grid.get(relative1) != null) {
                    return false;
                }

                Coordinate newCoordinate = grid
                    .get(name)
                    .relativeCoordinate(-x, -y);

                grid.put(relative1, newCoordinate);
                return true;
            }

            Coordinate c1 = grid.get(relative1);
            Coordinate c2 = grid.get(relative2);

            if (c1 == null && c2 != null) {
                int[] delta = grid.get(name).getDistance(c2);
                Coordinate newC1 = grid
                    .get(name)
                    .relativeCoordinate(-delta[0], -delta[1]);

                grid.put(relative1, newC1);
                return true;
            } else if (c1 != null && c2 == null) {
                int[] delta = grid.get(name).getDistance(c1);
                Coordinate newC2 = grid
                    .get(name)
                    .relativeCoordinate(-delta[0], -delta[1]);

                grid.put(relative1, newC2);
                return true;
            }

            // case 2 - if there is a relationship between relative1 and
            // relative2 then use that e.g if r1 +2,-4 from r2 and
            // this is a midpoint at 5,5 then r1 if +1, -2 from here and r2 is
            // -1, +2 from here

            return true;
        }
    }
}
