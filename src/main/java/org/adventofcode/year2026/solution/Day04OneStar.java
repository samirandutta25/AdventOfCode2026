package org.adventofcode.year2026.solution;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day04OneStar extends Solution<List<String>, Integer> {

    public Day04OneStar() {
        super(4, ProblemLevel.ONE_STAR);
    }

    @Override
    public List<String> parseInput(BufferedReader reader) throws IOException {
        List<String> inputList = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                inputList.add(trimmed);
            }
        }
        return inputList;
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
                // String matchstr = new String(matcherArray);
                // System.out.println(matchstr + "  "  + candString);
            }
            if (flag) {
                return i;
            }
        }
        return n;
    }

    @Override
    public Integer solve(List<String> input) {
        int sumOfElements = 0;
        for (String s : input) {
            int val = minimumRepeat(s);
            sumOfElements += val;
            // System.out.println(val);
        }
        return sumOfElements;
    }

    @Override
    public String stringifyResult(Integer result) {
        return String.valueOf(result);
    }

}
