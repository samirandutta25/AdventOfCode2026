/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.adventofcode.year2026;

import java.util.concurrent.Callable;

import org.adventofcode.year2026.execution.SolutionExecutor;
import org.adventofcode.year2026.factory.SolutionFactory;
import org.adventofcode.year2026.solution.ProblemLevel;
import org.adventofcode.year2026.solution.Solution;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 *
 * @author samirandutta
 */
@Command(name = "aoc2026", mixinStandardHelpOptions = true, description = "Run Advent of Code 2026 solutions.")
public class AdventOfCode2026 implements Callable<Integer> {

    @Option(names = {"-d", "--day"}, defaultValue = "0", description = "Day number (default: ${DEFAULT-VALUE}).")
    private int day;

    @Option(names = {"-l", "--level"}, defaultValue = "ONE_STAR", description = "Problem level: ONE_STAR or TWO_STAR.")
    private ProblemLevel level;

    @Override
    public Integer call() throws Exception {
        Solution<?, ?> solution = SolutionFactory.create(day, level);
        SolutionExecutor executor = new SolutionExecutor(solution, false);
        System.out.println(executor.execute());
        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new AdventOfCode2026()).execute(args);
        System.exit(exitCode);
    }
}
