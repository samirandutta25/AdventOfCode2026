package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day01OneStar extends Solution<List<Integer>, PriorityQueue<Integer>> {

    public Day01OneStar() {
        super(1, ProblemLevel.ONE_STAR);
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
    public PriorityQueue<Integer> solve(List<Integer> input) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : input) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
                Comparator.comparingInt(counts::get));
        for (int key : counts.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > 3) {
                minHeap.poll();
            }
        }
        return minHeap;
    }

    @Override
    public String stringifyResult(PriorityQueue<Integer> result) {
        long resultMultiplied = 1;
        while (!result.isEmpty()) {
            resultMultiplied *= result.poll();
        }

        return String.valueOf(resultMultiplied);
    }

}
