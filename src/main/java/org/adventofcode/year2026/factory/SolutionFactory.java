package org.adventofcode.year2026.factory;

import org.adventofcode.year2026.solution.Day00OneStar;
import org.adventofcode.year2026.solution.Day01OneStar;
import org.adventofcode.year2026.solution.Day01TwoStar;
import org.adventofcode.year2026.solution.Day02OneStar;
import org.adventofcode.year2026.solution.Day02TwoStar;
import org.adventofcode.year2026.solution.Day03OneStar;
import org.adventofcode.year2026.solution.Day03TwoStar;
import org.adventofcode.year2026.solution.Day04OneStar;
import org.adventofcode.year2026.solution.Day04TwoStar;
import org.adventofcode.year2026.solution.ProblemLevel;
import org.adventofcode.year2026.solution.Solution;

public class SolutionFactory {

    public static Solution<?, ?> create(int day, ProblemLevel level) {
        if (day == 0 && level == ProblemLevel.ONE_STAR) {
            return new Day00OneStar();
        }
        if (day == 1 && level == ProblemLevel.ONE_STAR) {
            return new Day01OneStar();
        }
        if (day == 1 && level == ProblemLevel.TWO_STAR) {
            return new Day01TwoStar();
        }
        if (day == 2 && level == ProblemLevel.ONE_STAR) {
            return new Day02OneStar();
        }
        if (day == 2 && level == ProblemLevel.TWO_STAR) {
            return new Day02TwoStar();
        }
        if (day == 3 && level == ProblemLevel.ONE_STAR) {
            return new Day03OneStar();
        }
        if (day == 3 && level == ProblemLevel.TWO_STAR) {
            return new Day03TwoStar();
        }
        if (day == 4 && level == ProblemLevel.ONE_STAR) {
            return new Day04OneStar();
        }
        if (day == 4 && level == ProblemLevel.TWO_STAR) {
            return new Day04TwoStar();
        }
        throw new IllegalArgumentException("Solution not Created for this Day now!");
    }
}
