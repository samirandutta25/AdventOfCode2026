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

    @Override
    public Integer solve(String input) {
        int steps = 0;
        Map<Character, Map<Character, Integer>> distance_map = new HashMap<>();
        distance_map = Map.of(
                'r', Map.of(
                        'o', 1,
                        'y', 2,
                        'g', 3,
                        'b', 4,
                        'v', 5,
                        'r', 6
                ),
                'o', Map.of(
                        'y', 1,
                        'g', 2,
                        'b', 3,
                        'v', 4,
                        'r', 5,
                        'o', 6
                ),
                'y', Map.of(
                        'g', 1,
                        'b', 2,
                        'v', 3,
                        'r', 4,
                        'o', 5,
                        'y', 6
                ),
                'g', Map.of(
                        'b', 1,
                        'v', 2,
                        'r', 3,
                        'o', 4,
                        'y', 5,
                        'g', 6
                ),
                'b', Map.of(
                        'v', 1,
                        'r', 2,
                        'o', 3,
                        'y', 4,
                        'g', 5,
                        'b', 6
                ),
                'v', Map.of(
                        'r', 1,
                        'o', 2,
                        'y', 3,
                        'g', 4,
                        'b', 5,
                        'v', 6
                )
        );
        Map<Character, Integer> counter = new HashMap<>();
        for (char ch : input.toCharArray()) {
            counter.put(ch, counter.getOrDefault(ch, 0) + 1);
        }

        String sequence = "rvbgyo";
        char start_char = 'r';
        for (char seq : sequence.toCharArray()) {
            if (counter.getOrDefault(seq, 0) > 0) {
                steps += distance_map.get(start_char).get(seq);
                steps += ( (counter.get(seq) - 1) * 6 );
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
