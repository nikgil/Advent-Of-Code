package dev.sirnik.aoc.y2026;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.sirnik.aoc.Day;

public class Day11 extends Day {

    private static final long accStarter = 2026L;

    private static final String itemString = "acc|-?\\d+";
    private static final String operationString = "(?<operation>\\+|-)";
    private static final String conditionalString = "(?<condition> if acc (?<equality>\\<|\\>) (?<num>-?\\d+))?";

    private static final String fullPatternString = "acc = (?<item1>"
        + itemString + ") " + operationString + " (?<item2>" + itemString
        + ")" + conditionalString;

    public Day11() {
        super(11);
    }

    @Override
    public void solvePart1(String[] input) {
        Pattern p = Pattern.compile(fullPatternString);

        long acc = accStarter;

        for (String row : input) {
            acc = performAction(acc, row, p);
        }

        System.out.println(acc);
    }

    @Override
    public void solvePart2(String[] input) {
        Pattern p = Pattern.compile(fullPatternString);
        List<Node> set = new ArrayList<>();
        set
            .add(
                new Node(
                    accStarter,
                    accStarter
                )
            );

        for (int i = input.length - 1; i >= 0; i--) {
            set = performReverseAction(set, input[i], p);
        }

        long count = 0L;

        // System.out.println(set);
        for (Node n : set) {
            count += n.range();
        }

        System.out.println(count);
    }

    private List<Node> mergeList(List<Node> prev) {
        if (prev.isEmpty()) {
            return prev;
        }

        Stack<Node> out = new Stack<>();
        Collections.sort(prev);

        out.push(prev.get(0));

        for (int i = 1; i < prev.size(); i++) {
            Node previousNode = out.pop();
            Node cur = prev.get(i);

            Node merged = Node.joinNodes(previousNode, cur);

            if (merged == null) {
                out.push(previousNode);
                out.push(cur);
            } else {
                out.push(merged);
            }
        }

        return new ArrayList<>(out);
    }

    private long performAction(
        long cur,
        String input,
        Pattern pattern
    ) {
        Matcher m = pattern.matcher(input);

        if (!m.matches()) {
            System.out.println("ERROR: " + input);
            return cur;
        }

        String conditionalGroup = m.group("condition");

        if (conditionalGroup != null) {
            if (!passesCondition(
                cur, m.group("equality").charAt(0),
                Long.parseLong(m.group("num"))
            )) {
                return cur;
            }
        }

        String item1 = m.group("item1");
        String item2 = m.group("item2");

        String operation = m.group("operation");

        long val1 = item1.equals("acc") ? cur : Long.parseLong(item1);
        long val2 = item2.equals("acc") ? cur : Long.parseLong(item2);

        if (operation.equals("-")) {
            val2 *= -1;
        }

        return val1 + val2;
    }

    private boolean passesCondition(
        long acc,
        char equality,
        long num
    ) {
        if (equality == '>') {
            return acc > num;
        }

        return acc < num;
    }

    private List<Node> performReverseAction(
        List<Node> prev,
        String input,
        Pattern p
    ) {
        List<Node> lst = new ArrayList<>();
        Matcher m = p.matcher(input);

        if (!m.matches()) {
            System.out.println("ERROR: " + input);
            return lst;
        }

        for (Node val : prev) {
            String item1 = m.group("item1");
            String item2 = m.group("item2");
            char operation = m.group("operation").charAt(0);
            boolean hasCondition = m.group("condition") != null;
            boolean isAccFirst = item1.equals("acc");

            long op = isAccFirst ? Long.parseLong(item2)
                : Long.parseLong(item1);

            if (!hasCondition) {
                lst
                    .add(
                        applyAction(
                            val, operation, op, isAccFirst, false
                        )
                    );
            } else {
                // Node
                long split = Long.parseLong(m.group("num"));
                char equality = m.group("equality").charAt(0);

                Node n = applyAction(val, operation, op, isAccFirst, false);
                Node[] splitNodes = Node.splitNodes(n, split, equality == '>');
                Node allowedToInsert = null;
                Node revert = null;

                if (equality == '>') {
                    allowedToInsert = splitNodes[1];
                    revert = splitNodes[0];
                } else {
                    allowedToInsert = splitNodes[0];
                    revert = splitNodes[1];
                }

                if (allowedToInsert != null) {
                    lst.add(allowedToInsert);
                }

                if (revert != null) {
                    revert = applyAction(
                        revert, operation, op, isAccFirst, true
                    );
                    lst.add(revert);
                }
            }
        }

        return mergeList(lst);
    }

    private Node applyAction(
        Node in,
        char operation,
        long number,
        boolean isAccFirst,
        boolean isRevert
    ) {
        if (isAccFirst) {
            if (operation == '-') {
                number *= -1;
            }

            return in.add(isRevert ? number : -number);
        } else {
            if (operation == '-') {
                in = in.invert();
            }

            return in.add(isRevert ? -number : number);
        }
    }

    static record Node(
        long lo,
        long hi
    ) implements Comparable<Node> {

        Node invert() {
            long newLo = hi * -1;
            long newHi = lo * -1;

            return new Node(
                newLo,
                newHi
            );
        }

        Node add(long num) {
            return new Node(
                this.lo + num,
                this.hi + num
            );
        }

        long range() {
            return hi - lo + 1;
        }

        static Node joinNodes(
            Node n1,
            Node n2
        ) {
            if (n1.compareTo(n2) > 0) {
                return joinNodes(n2, n1);
            }

            if (n2.lo - n1.hi > 1) {
                return null;
            }

            long min = Math.min(n1.lo, n2.lo);
            long max = Math.max(n1.hi, n2.hi);

            return new Node(
                min,
                max
            );
        }

        static Node[] splitNodes(
            Node n,
            long split,
            boolean splitToLeft
        ) {
            if (split > n.hi) {
                return new Node[] { n, null };
            }

            if (split < n.lo) {
                return new Node[] { null, n };
            }

            long left = splitToLeft ? split : split - 1;
            long right = splitToLeft ? split + 1 : split;

            Node n1 = new Node(
                n.lo,
                left
            );
            Node n2 = new Node(
                right,
                n.hi
            );

            return new Node[] { n1, n2 };
        }

        @Override
        public int compareTo(Node other) {
            return Long.compare(this.lo, other.lo);
        }
    }
}
