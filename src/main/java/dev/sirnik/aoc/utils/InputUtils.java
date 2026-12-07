package dev.sirnik.aoc.utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;

import dev.sirnik.aoc.Day;

public class InputUtils {

    private InputUtils() {
    }

    public static <T1, T2> List<List<T1>> toGenericGrid(
        T2[][] input,
        Function<T2, T1> mappingFunction
    ) {
        List<List<T1>> grid = new ArrayList<>();

        for (int i = 0; i < input.length; i++) {
            grid.add(new ArrayList<>());

            for (int j = 0; j < input[i].length; j++) {
                grid.get(i).add(mappingFunction.apply(input[i][j]));
            }
        }

        return grid;
    }

    public static Character[][] toCharGrid(String[] input) {
        Character[][] grid = new Character[input.length][input[0].length()];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                grid[i][j] = input[i].charAt(j);
            }
        }

        return grid;
    }

    public static Integer[][] toIntGrid(String[] input) {
        Integer[][] grid = new Integer[input.length][input[0].length()];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                grid[i][j] = input[i].charAt(j) - '0';
            }
        }

        return grid;
    }

    public static <T> ValidMove isGridSpaceValid(
        int[] coord,
        T[][] grid,
        Optional<BiPredicate<int[], T[][]>> otherConditions
    ) {
        int x = coord[0];
        int y = coord[1];

        if (y < 0 || y >= grid.length) {
            return ValidMove.Y_OOB;
        }

        if (x < 0 || x >= grid[y].length) {
            return ValidMove.X_OOB;
        }

        return otherConditions
            .orElse(
                (
                    var1,
                    var2) -> true
            )
            .test(coord, grid) ? ValidMove.VALID
                : ValidMove.FAILS_PREDICATE;
    }

    public static String[] parseDateFile(
        int year,
        int date
    ) throws IOException {
        String path = String.format("/y%d/Day%d.txt", year, date);

        try (InputStream stream = InputUtils.class.getResourceAsStream(path)) {
            if (stream == null) {
                throw new FileNotFoundException("Resource not found: " + path);
            }

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                    stream,
                    StandardCharsets.UTF_8
                )
            );
            return reader.lines().toArray(String[]::new);
        }
    }

    public static Day getDayDynamically(
        int year,
        int day
    )
        throws InstantiationException, IllegalAccessException,
        IllegalArgumentException, InvocationTargetException,
        NoSuchMethodException, SecurityException, ClassNotFoundException {
        Class<? extends Day> dayClass = Class
            .forName(String.format("dev.sirnik.aoc.y%d.Day%d", year, day))
            .asSubclass(Day.class);
        return dayClass.getDeclaredConstructor().newInstance();
    }
}
