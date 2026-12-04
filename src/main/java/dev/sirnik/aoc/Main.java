package dev.sirnik.aoc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;

import dev.sirnik.aoc.utils.InputUtils;

public class Main {
    public static void main(String[] args)
            throws IOException, ClassNotFoundException, InstantiationException, IllegalAccessException,
            IllegalArgumentException, InvocationTargetException, NoSuchMethodException, SecurityException {
        LocalDate date = LocalDate.now();
        int year;
        int day;

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("What year? (leave blank for current) ");
            String yearString = reader.readLine();

            if (yearString == null || yearString.isBlank()) {
                year = date.getYear();
            } else {
                year = Integer.parseInt(yearString);
            }

            System.out.print("What day? (leave blank for current) ");
            String dayString = reader.readLine();

            if (dayString == null || dayString.isBlank()) {
                day = date.getDayOfMonth();
            } else {
                day = Integer.parseInt(dayString);
            }
        }

        Class dayClass = Class.forName(String.format("dev.sirnik.aoc.y%d.Day%d", year, day));
        Day aocDay = (Day) dayClass.getDeclaredConstructor().newInstance();

        String[] input = InputUtils.parseDateFile(year, day);

        System.out.println("=====[Level 1]=====");
        aocDay.solvePart1(input);
        System.out.println("===================");
        System.out.println("=====[Level 2]=====");
        aocDay.solvePart2(input);
        System.out.println("===================");
    }
}