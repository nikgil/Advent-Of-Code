package dev.sirnik.aoc.y2025;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.sirnik.aoc.Day;

public class Day2 extends Day {

    public Day2() {
        super(2);
    }

    @Override
    public void solvePart1(String[] input) {
        Pattern p = Pattern.compile("(?<from>\\d+)-(?<to>\\d+)");

        long totalSum = 0L;

        String[] split = input[0].split(",");

        for (String instruction : split) {
            Matcher m = p.matcher(instruction);

            if (!m.matches()) {
                continue;
            }

            long from = Long.parseLong(m.group("from"));
            long to = Long.parseLong(m.group("to"));

            totalSum += getCount(from, to, false);
        }

        System.out.println(totalSum);
    }

    @Override
    public void solvePart2(String[] input) {
        Pattern p = Pattern.compile("(?<from>\\d+)-(?<to>\\d+)");

        long totalSum = 0L;

        String[] split = input[0].split(",");

        for (String instruction : split) {
            Matcher m = p.matcher(instruction);

            if (!m.matches()) {
                continue;
            }

            long from = Long.parseLong(m.group("from"));
            long to = Long.parseLong(m.group("to"));

            totalSum += getCount(from, to, true);
        }

        System.out.println(totalSum);
    }

    private long getCount(
        long from,
        long to,
        boolean countUp
    ) {
        long sum = 0L;

        for (long itr = from; itr <= to; itr++) {
            String str = Long.toString(itr);

            if (countUp) {
                boolean isSplittable = isComprisedOfSubstring(str);

                if (isSplittable) {
                    sum += itr;
                }
            } else {
                if (str.length() % 2 != 0) {
                    continue;
                }
                String half = str.substring(0, str.length() / 2);

                if (str.equals(half + half)) {
                    sum += itr;
                }
            }
        }

        return sum;
    }

    private boolean isComprisedOfSubstring(String haystack) {
        for (int i = 1; i <= haystack.length() / 2; i++) {
            if (haystack.length() % i != 0) {
                continue;
            }

            int count = haystack.length() / i;
            String sub = haystack.substring(0, i);
            StringBuilder sb = new StringBuilder(sub);

            for (int j = 1; j < count; j++) {
                sb.append(sub);
            }

            if (sb.toString().equals(haystack)) {
                return true;
            }
        }

        return false;
    }
}
