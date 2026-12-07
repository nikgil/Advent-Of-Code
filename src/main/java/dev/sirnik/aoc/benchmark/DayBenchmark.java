package dev.sirnik.aoc.benchmark;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Warmup;

import dev.sirnik.aoc.Day;
import dev.sirnik.aoc.utils.InputUtils;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(1)
@State(Scope.Benchmark)
@Warmup(iterations = 2, time = 5, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 5, timeUnit = TimeUnit.SECONDS)
public class DayBenchmark {

    @Param({ "2026" })
    public int year;

    @Param({ "1" })
    public int day;

    public String[] dayInput;
    public Day targetDay;
    private PrintStream originalOut;

    @Setup(Level.Trial)
    public void prepDay() throws InstantiationException, IllegalAccessException,
        IllegalArgumentException,
        InvocationTargetException, NoSuchMethodException, SecurityException,
        ClassNotFoundException, IOException {
        dayInput = InputUtils.parseDateFile(year, day);
        targetDay = InputUtils.getDayDynamically(year, day);

        originalOut = System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
    }

    @TearDown(Level.Trial)
    public void restoreOutput() {
        System.setOut(originalOut);
    }

    @Benchmark
    public void runPart1() {
        targetDay.solvePart1(dayInput);
    }

    @Benchmark
    public void runPart2() {
        targetDay.solvePart2(dayInput);
    }
}
