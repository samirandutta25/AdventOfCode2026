package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day02TwoStar extends Solution<String, Integer> {

    public Day02TwoStar() {
        super(2, ProblemLevel.TWO_STAR);
    }

    @Override
    public String parseInput(BufferedReader reader) throws IOException {
        String line;
        line = reader.readLine();
        return line;
    }

    private int getDistance(char start_char, char end_char) {
        String sequence = "roygbvroygbv";
        int start_index = sequence.indexOf(start_char);
        int end_index = sequence.indexOf(end_char, start_index+1);
        return Math.abs(end_index - start_index);
    }

    @Override
    public Integer solve(String input) {
        int steps = 0;
        Map<Character, Integer> counter = new HashMap<>();
        for (char ch : input.toCharArray()) {
            counter.put(ch, counter.getOrDefault(ch, 0) + 1);
        }

        String sequence = "rvbgyo";
        char start_char = 'r';
        for (char seq : sequence.toCharArray()) {
            if (counter.getOrDefault(seq, 0) > 0) {
                steps += getDistance(start_char, seq);
                steps += ((counter.get(seq) - 1) * 6);
                start_char = seq;
            }
        }
        return steps;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
