package dev.sirnik.aoc.y2026;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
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
        Set<String> keys = new HashSet<>();
        List<Equation> equations = new ArrayList<>();

        for (String s : input) {
            Matcher absMatcher = absolute.matcher(s);
            Matcher relMatcher = relative.matcher(s);
            Matcher betMatcher = between.matcher(s);

            if (absMatcher.matches()) {
                String name = absMatcher.group("target");
                String[] locString = absMatcher.group("location").split(",");
                long x = Long.parseLong(locString[0]);
                long y = Long.parseLong(locString[1]);

                equations
                    .add(
                        new Equation(
                            Map.of(name, 1.0),
                            x,
                            y,
                            false
                        )
                    );

                keys.add(name);
                continue;
            }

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

                equations
                    .add(
                        new Equation(
                            Map.of(name, 1.0, target, -1.0),
                            x,
                            y,
                            false
                        )
                    );

                keys.add(name);
                keys.add(target);
                continue;
            }

            if (betMatcher.matches()) {
                String name = betMatcher.group("target");
                String target1 = betMatcher.group("relative1");
                String target2 = betMatcher.group("relative2");

                equations
                    .add(
                        new Equation(
                            Map.of(name, 2.0, target1, -1.0, target2, -1.0),
                            0L,
                            0L,
                            false
                        )
                    );

                keys.add(name);
                keys.add(target1);
                keys.add(target2);
            }
        }

        for (String s : keys) {
            List<Equation> eq = new ArrayList<>();
            Equation target = null;

            for (Equation equation : equations) {
                // found a value with entry
                if (equation.values().getOrDefault(s, 0.0) != 0.0
                    && !equation.usedAsPivot()) {
                    target = equation;
                    break;
                }
            }

            if (target == null) {
                continue;
            }

            Equation normalised = target.normalise(s);
            eq.add(normalised);

            for (Equation equation : equations) {
                if (equation.equals(target)) {
                    continue;
                }

                eq.add(equation.applyClearance(normalised, s));
            }

            equations = eq;
        }

        for (Equation equation : equations) {
            String normalisedKey = equation.getKeyIfNormalised();

            if (normalisedKey == null) {
                continue;
            }

            if (normalisedKey.equals("X")) {
                System.out.println(equation.x() + "," + equation.y());
                return;
            }
        }
        System.out.println("NOT FOUND (somehow)");
    }

    private static record Equation(
        Map<String, Double> values,
        double x,
        double y,
        boolean usedAsPivot
    ) {
        // normalise to key = 1
        Equation normalise(String key) {
            Double d = values.getOrDefault(key, 0.0);

            // we can't do this
            if (d == 0.0) {
                return this;
            }

            Map<String, Double> newValues = new HashMap<>();
            for (Map.Entry<String, Double> other : values.entrySet()) {
                newValues.put(other.getKey(), other.getValue() / d);
            }

            return new Equation(
                newValues,
                x / d,
                y / d,
                true
            );
        }

        Equation applyClearance(
            Equation other,
            String key
        ) {
            Double val = values.get(key);

            if (val == null) {
                return this;
            }

            Map<String, Double> newValues = new HashMap<>(values);

            for (Map.Entry<String, Double> parentKey : other.values
                .entrySet()) {
                Double curVal = newValues.getOrDefault(parentKey.getKey(), 0.0);
                curVal -= (val * parentKey.getValue());

                newValues.put(parentKey.getKey(), curVal);
            }

            return new Equation(
                newValues,
                x - (other.x * val),
                y - (other.y * val),
                usedAsPivot
            );
        }

        String getKeyIfNormalised() {
            String key = null;

            for (Map.Entry<String, Double> e : values.entrySet()) {
                if (e.getValue() != 0.0) {
                    if (key != null) {
                        return null; // not normalised
                    }

                    key = e.getKey();
                }
            }

            return key;
        }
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
    }
}
