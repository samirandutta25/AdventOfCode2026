package org.adventofcode.year2026.execution;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.adventofcode.year2026.solution.Solution;

public class SolutionExecutor {

    private final String inputFileString;
    private final Path inputFilePath;
    private final boolean silent;
    private final Solution<?, ?> solution;

    public SolutionExecutor(Solution<?, ?> solution, boolean silent) {
        this.solution = solution;
        this.inputFileString = this.solution.getInputPathString();
        this.inputFilePath = Path.of(this.inputFileString);
        this.silent = silent;
    }

    public String execute() throws IOException {
        String resultString;
        try (BufferedReader reader = Files.newBufferedReader(inputFilePath)) {
            resultString = solution.execute(reader);
        }
        if (!silent) {
            return this.solution.getDisplayString()
                    + System.lineSeparator()
                    + "--------------------"
                    + System.lineSeparator()
                    + resultString;
        }
        return resultString;
    }
}
