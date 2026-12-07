package dev.sirnik.aoc.y2026;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

import dev.sirnik.aoc.Day;

public class Day1 extends Day {

    public Day1() {
        super(1);
    }

    @Override
    public void solvePart1(String[] input) {
        Map<Integer, Long> counts = new HashMap<>();
        Queue<Integer> queue = new PriorityQueue<>(
            (
                a,
                b) -> Long
                    .compare(
                        counts.getOrDefault(b, 0L),
                        counts.getOrDefault(a, 0L)
                    )
        );

        for (String s : input) {
            int num = Integer.parseInt(s);

            counts.put(num, counts.getOrDefault(num, 0L) + 1);
        }

        for (int i : counts.keySet()) {
            queue.offer(i);
        }

        long sum = 1L;

        for (int i = 0; i < 3; i++) {
            sum *= queue.poll();
        }

        System.out.println(sum);
    }

    @Override
    public void solvePart2(String[] input) {
        Map<Integer, Long> counts = new HashMap<>();
        Queue<Integer> queue = new PriorityQueue<>(
            (
                a,
                b) -> Long
                    .compare(
                        counts.getOrDefault(a, 0L),
                        counts.getOrDefault(b, 0L)
                    )
        );

        for (String s : input) {
            int num = Integer.parseInt(s);

            counts.put(num, counts.getOrDefault(num, 0L) + 1);
        }

        for (int i : counts.keySet()) {
            queue.offer(i);
        }

        long sum = 1L;

        for (int i = 0; i < 3; i++) {
            sum *= queue.poll();
        }

        System.out.println(sum);
    }

}
