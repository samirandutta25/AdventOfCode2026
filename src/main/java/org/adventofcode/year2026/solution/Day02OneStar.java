package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;

public class Day02OneStar extends Solution<String, Integer> {

    public Day02OneStar() {
        super(2, ProblemLevel.ONE_STAR);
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
        int counter = 0;
        char start_char = 'r';
        for (char ch : input.toCharArray()) {
            counter += getDistance(start_char, ch);
            start_char = ch;
        }
        return counter;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
