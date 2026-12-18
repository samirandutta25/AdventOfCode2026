package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public abstract class Solution<I, R> {

    // Needed per problem instance
    private final int problemDay;
    private final ProblemLevel problemLevel;
    private final String problemURL;
    private final String inputPathString;

    Solution(int problemDay, ProblemLevel problemLevel) {
        this.problemDay = problemDay;
        this.problemLevel = problemLevel;
        this.problemURL = String.format("https://adventofcode.com/2026/day/%s", this.problemDay);
        this.inputPathString = Path.of(loadInputDirectory(), String.valueOf(problemDay), "input.txt").toString();
    }

    public int getProblemDay() {
        return this.problemDay;
    }

    public String getInputPathString() {
        return this.inputPathString;
    }

    public int getProblemLevel() {
        return this.problemLevel.getLevel();
    }

    public String getProblemURL() {
        return this.problemURL;
    }

    public String getDisplayString() {
        return String.format("Days: %02d [%s]", this.problemDay, this.problemURL);
    }

    public static String loadInputDirectory() {
        Properties config = new Properties();
        Path configPath = Path.of("config.properties");

        if (Files.isRegularFile(configPath)) {
            try (BufferedReader reader = Files.newBufferedReader(configPath)) {
                config.load(reader);
            } catch (IOException exception) {
                throw new IllegalStateException("Unable to read configuration file: " + configPath, exception);
            }
        }

        String inputDirectory = config.getProperty("input.directory");
        if (inputDirectory == null) {
            inputDirectory = config.getProperty("inputDirectory");
        }

        if (inputDirectory == null || inputDirectory.isBlank()) {
            inputDirectory = Path.of("resources", "days").toString();
        }

        return inputDirectory.trim();
    }

    // Template method composed of a lot of abstarct methods
    public final String execute(BufferedReader reader) throws IOException {
        I input = parseInput(reader);
        R result = solve(input);
        String resultString = stringifyResult(result);
        return resultString;
    }

    public abstract I parseInput(BufferedReader reader) throws IOException;

    public abstract R solve(I input);

    public abstract String stringifyResult(R result);
}
