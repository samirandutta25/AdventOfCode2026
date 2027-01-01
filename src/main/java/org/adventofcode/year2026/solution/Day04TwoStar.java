package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;

public class Day04TwoStar extends Solution<String, Integer> {

    public Day04TwoStar() {
        super(4, ProblemLevel.ONE_STAR);
    }

    @Override
    public String parseInput(BufferedReader reader) throws IOException {
        String inputString;
        String line;
        StringBuilder sb = new StringBuilder();
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                sb.append(trimmed);
            }
        }
        return sb.toString();
    }

    private boolean compareStrings(char[] matcher, char[] candidate) {
        if (candidate.length > matcher.length) {
            return false;
        }
        for (int i = 0; i < candidate.length; i++) {
            if (candidate[i] != '?' && matcher[i] != '?' && candidate[i] != matcher[i]) {
                return false;
            }
            if (candidate[i] == '?'){
                continue;
            }
            if (matcher[i] == '?'){
                matcher[i] = candidate[i];
            }
        }
        return true;
    }

    private Integer minimumRepeat(String s) {
        int n = s.length();
        for (int i = 1; i <= n; i++) {
            String matcher = s.substring(0, i);
            char[] matcherArray = matcher.toCharArray();
            boolean flag = true;
            for (int j = 0; j < n; j += i) {
                int end = Math.min(n, j + i);
                String candString = s.substring(j, end);
                if(!compareStrings(matcherArray, candString.toCharArray())){
                    flag = false;
                    break;
                }
            }
            if (flag) {
                // System.out.println(matcherArray);
                return i;
            }
        }
        return n;
    }

    @Override
    public Integer solve(String input) {
        // System.out.println(input);
        int val = minimumRepeat(input);
        return val;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
