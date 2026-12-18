package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day00OneStar extends Solution<List<Integer>, Integer> {

    public Day00OneStar() {
        super(0, ProblemLevel.ONE_STAR);
    }

    @Override
    public List<Integer> parseInput(BufferedReader reader) throws IOException {
        List<Integer> inputList = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                inputList.add(Integer.valueOf(trimmed));
            }
        }
        return inputList;
    }

    @Override
    public Integer solve(List<Integer> input) {
        int sumOfElements = 0;
        for (int num : input) {
            sumOfElements += num;
        }
        return sumOfElements;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
