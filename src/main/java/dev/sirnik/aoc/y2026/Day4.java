package dev.sirnik.aoc.y2026;

import dev.sirnik.aoc.Day;

public class Day4 extends Day {

    public Day4() {
        super(4);
    }

    @Override
    public void solvePart1(String[] input) {
        long sum = 0L;

        for (String s : input) {
            sum += findMinSize(s);
        }

        System.out.println(sum);
    }

    @Override
    public void solvePart2(String[] input) {
        StringBuilder sb = new StringBuilder();

        for (String s : input) {
            sb.append(s);
        }

        solvePart1(new String[] { sb.toString() });
    }

    private int findMinSize(String s) {
        for (int i = 1; i <= s.length(); i++) {
            if (isValid(i, s)) {
                return i;
            }
        }

        return -1;
    }

    private boolean isValid(
        int size,
        String haystack
    ) {
        Character[] arr = new Character[size];

        for (int i = 0; i < haystack.length(); i++) {
            char c = haystack.charAt(i);

            if (c == '?') {
                continue;
            }

            int idx = i % size;

            if (arr[idx] != null && arr[idx] != c) {
                return false;
            }

            arr[idx] = c;
        }

        return true;
    }
}
