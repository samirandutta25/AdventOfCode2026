package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day03OneStar extends Solution<List<char[]>, Integer> {

    public Day03OneStar() {
        super(3, ProblemLevel.ONE_STAR);
    }

    @Override
    public List<char[]> parseInput(BufferedReader reader) throws IOException {
        String line;
        line = reader.readLine();
        List<char[]> lines = new ArrayList<>();
        lines.add(line.toCharArray());
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                lines.add(line.toCharArray());
            }
        }
        return lines;
    }

    @Override
    public Integer solve(List<char[]> input) {
        int n = input.size();
        int m = input.get(0).length;
        int counter = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if (input.get(i)[j] == '.') {
                    continue;
                }

                for (int k = j+1; k < m; k++) {
                    if(input.get(i)[k] == '#') {
                        int dy = k - j;
                        if (i + dy >= n) {
                            break;
                        }
                        if (input.get(i + dy)[j] == '#' && input.get(i + dy)[k] == '#') {
                            counter++;
                        }
                    }
                }
            }
        }
        return counter;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
