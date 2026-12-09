package dev.sirnik.aoc.y2026;

import dev.sirnik.aoc.Day;

public class Day8 extends Day {

    public Day8() {
        super(8);
    }

    @Override
    public void solvePart1(String[] input) {
        String seed = input[0].replace("Seed: ", "");
        int start = Integer.parseInt(input[1].replace("Password start: ", ""));
        int length = Integer
            .parseInt(input[2].replace("Password length: ", ""));

        StringBuilder sb = new StringBuilder(seed);
        int step = 1;

        while (sb.length() < start + length) {
            StringBuilder inner = new StringBuilder();

            for (int i = 0; i < step; i++) {
                inner.append(sb.charAt((step - 1) + i));
            }

            sb.append(inner.reverse().toString());
            ++step;
        }

        System.out
            .println(sb.toString().substring(start - 1, start + length - 1));
    }

    @Override
    public void solvePart2(String[] input) {
        String seed = input[0].replace("Seed: ", "");
        long start = Long.parseLong(input[1].replace("Password start: ", ""))
            + 100_000_000_000_000L;
        long length = Long
            .parseLong(input[2].replace("Password length: ", ""));
        long L = seed.length();

        StringBuilder sb = new StringBuilder();

        for (long p = start; p < start + length; p++) {
            long pos = p;

            while (pos > L) {
                long T = pos - L;
                long step = (long) Math.ceil((-1 + Math.sqrt(1 + 8 * T)) / 2);
                long prev = L + step * (step - 1) / 2;
                long k = pos - prev;
                pos = 2 * step - k;
            }

            sb.append(seed.charAt((int) pos - 1));
        }

        System.out.println(sb.toString());
    }

}
