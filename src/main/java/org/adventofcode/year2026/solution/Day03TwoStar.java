package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

record Pair(int x, int y) {}

public class Day03TwoStar extends Solution<List<char[]>, Integer> {

    public Day03TwoStar() {
        super(3, ProblemLevel.TWO_STAR);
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

        Set<Pair> pointSet = new HashSet<>();
        Set<Set<Pair>> squares = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (input.get(i)[j] == '#') {
                    pointSet.add(new Pair(i, j));
                }
            }
        }

        for (Pair start : pointSet) {
            for (Pair end : pointSet) {
                int dx = end.x() - start.x();
                int dy = end.y() - start.y();
                if (dx == 0 && dy == 0) {
                    continue;
                }

                Pair firstCorner = new Pair(start.x() + dy, start.y() - dx);
                Pair secondCorner = new Pair(end.x() + dy, end.y() - dx);
                if (pointSet.contains(firstCorner) && pointSet.contains(secondCorner)) {
                    squares.add(Set.of(start, end, firstCorner, secondCorner));
                }

                Pair oppositeFirstCorner = new Pair(start.x() - dy, start.y() + dx);
                Pair oppositeSecondCorner = new Pair(end.x() - dy, end.y() + dx);
                if (pointSet.contains(oppositeFirstCorner) && pointSet.contains(oppositeSecondCorner)) {
                    squares.add(Set.of(start, end, oppositeFirstCorner, oppositeSecondCorner));
                }
            }
        }

        return squares.size();
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
