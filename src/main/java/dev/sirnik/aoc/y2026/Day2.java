package dev.sirnik.aoc.y2026;

import java.util.HashMap;
import java.util.Map;

import dev.sirnik.aoc.Day;

public class Day2 extends Day {

    public Day2() {
        super(2);
    }

    @Override
    public void solvePart1(String[] input) {
        String val = input[0];
        long sum = 0L;
        Map<Character, Long> map = Map
            .of(
                'r', 0L,
                'o', 1L,
                'y', 2L,
                'g', 3L,
                'b', 4L,
                'v', 5L
            );

        long prev = 0;
        for (char c : val.toCharArray()) {
            long cur = map.get(c);

            if (prev >= cur) {
                sum += map.size() - (prev - cur);
            } else {
                sum += cur - prev;
            }

            prev = cur;
        }

        System.out.println(sum);
    }

    @Override
    public void solvePart2(String[] input) {
        String val = input[0];
        long sum = 0L;
        Map<Character, Long> map = Map
            .of(
                'r', 0L,
                'o', 1L,
                'y', 2L,
                'g', 3L,
                'b', 4L,
                'v', 5L
            );

        Map<Character, Long> counts = new HashMap<>();

        for (char c : val.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0L) + 1);
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < counts.getOrDefault('r', 0L); i++) {
            sb.append('r');
        }

        for (int i = 0; i < counts.getOrDefault('v', 0L); i++) {
            sb.append('v');
        }

        for (int i = 0; i < counts.getOrDefault('b', 0L); i++) {
            sb.append('b');
        }

        for (int i = 0; i < counts.getOrDefault('g', 0L); i++) {
            sb.append('g');
        }

        for (int i = 0; i < counts.getOrDefault('y', 0L); i++) {
            sb.append('y');
        }

        for (int i = 0; i < counts.getOrDefault('o', 0L); i++) {
            sb.append('o');
        }

        val = sb.toString();

        long prev = 0;
        for (char c : val.toCharArray()) {
            long cur = map.get(c);

            if (prev >= cur) {
                sum += map.size() - (prev - cur);
            } else {
                sum += cur - prev;
            }

            prev = cur;
            // System.out.println(sum);
        }

        System.out.println(sum);
    }
}
