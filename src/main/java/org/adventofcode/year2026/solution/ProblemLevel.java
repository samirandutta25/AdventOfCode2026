package org.adventofcode.year2026.solution;

public enum ProblemLevel {
    ONE_STAR(1),
    TWO_STAR(2);

    private final int level;

    ProblemLevel(int level) {
        this.level = level;
    }

    public int getLevel() {
        return this.level;
    }
}
