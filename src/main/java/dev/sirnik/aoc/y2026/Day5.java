package dev.sirnik.aoc.y2026;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.sirnik.aoc.Day;

public class Day5 extends Day {

    public Day5() {
        super(5);
    }

    @Override
    public void solvePart1(String[] input) {
        long sum = 0;
        String[] splitInstructions = input[0].split(" ");
        Set<Long> set = new HashSet<>();

        for (int i = 1; i <= 3; i++) {
            getSum(0L, i, splitInstructions, set);
        }

        for (long num : set) {
            sum += num;
        }

        System.out.println(sum);
    }

    @Override
    public void solvePart2(String[] input) {
        long sum = 0;
        String[] splitInstructions = input[0].split(" ");
        Set<Long> set = new HashSet<>();

        getSum2(0L, splitInstructions, set);

        for (long num : set) {
            sum += num;
        }

        System.out.println(sum);
    }

    private void getSum2(
        long sum,
        String[] inputs,
        Set<Long> set
    ) {
        set.add(sum);
        for (String s : inputs) {
            long patternUsed = runExecution(s, sum);

            if (patternUsed > 9999 || set.contains(patternUsed)) {
                continue;
            }

            getSum2(patternUsed, inputs, set);
        }
    }

    private void getSum(
        long sum,
        int maxInstructions,
        String[] inputs,
        Set<Long> set
    ) {
        if (maxInstructions == 0) {
            set.add(sum);
            return;
        }

        for (String s : inputs) {
            long patternUsed = runExecution(s, sum);
            getSum(patternUsed, maxInstructions - 1, inputs, set);
        }
    }

    private long runExecution(
        String input,
        long num
    ) {
        Pattern convertPattern = Pattern
            .compile("\\[(?<from>\\d+)->(?<to>\\d+)\\]");
        Pattern multPattern = Pattern.compile("\\[\\*(?<to>\\d+)\\]");
        Pattern divPattern = Pattern.compile("\\[/(?<to>\\d+)\\]");
        Pattern appendPattern = Pattern.compile("\\[(?<to>\\d+)\\]");

        Matcher convertMatcher = convertPattern.matcher(input);
        Matcher multMatcher = multPattern.matcher(input);
        Matcher divMatcher = divPattern.matcher(input);
        Matcher appendMatcher = appendPattern.matcher(input);

        if (input.equals("[oct]")) {
            return toOctal(num);
        } else if (input.equals("[bksp]")) {
            return backspace(num);
        } else if (convertMatcher.matches()) {
            return convert(
                num, Long.parseLong(convertMatcher.group("from")),
                Long.parseLong(convertMatcher.group("to"))
            );
        } else if (multMatcher.matches()) {
            return mult(num, Long.parseLong(multMatcher.group("to")));
        } else if (divMatcher.matches()) {
            return div(num, Long.parseLong(divMatcher.group("to")));
        } else if (appendMatcher.matches()) {
            return append(num, Long.parseLong(appendMatcher.group("to")));
        }

        return num;
    }

    // [num]
    private long append(
        long acc,
        long newNum
    ) {
        acc *= 10;
        return acc + newNum;
    }

    // [*num]
    private long mult(
        long acc,
        long newNum
    ) {
        return acc * newNum;
    }

    // [/num]
    private long div(
        long acc,
        long newNum
    ) {
        return acc / newNum;
    }

    // [num1->num2]
    private long convert(
        long acc,
        long fromNum,
        long toNum
    ) {
        String numString = Long.toString(acc);

        numString = numString
            .replaceAll(
                String.format("%d", fromNum), String.format("%d", toNum)
            );

        return Long.parseLong(numString);
    }

    // [oct]
    private long toOctal(long acc) {
        String octalString = Long.toOctalString(acc);

        return Long.parseLong(octalString);
    }

    // [bksp]
    private long backspace(long acc) {
        return acc / 10;
    }
}
