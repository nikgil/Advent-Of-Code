package dev.sirnik.aoc;

public record TestPair(String input, String targetOutput) {
    public String[] inputAsArray() {
        return input.split("\n");
    }
}
