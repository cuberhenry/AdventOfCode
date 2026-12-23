package com.aoc.mylibrary;

import java.util.PriorityQueue;
import java.util.Set;

/**
 * A node in an A* algorithm solver.
 */
public abstract class AStarNode implements Comparable<AStarNode> {
    /**
     * The total weight of steps taken so far.
     */
    private final long g;
    /**
     * The expected weight of future steps.
     */
    private Long h;

    /**
     * Constructor of only existing steps.
     * 
     * @param g the total weight of steps taken so far
     */
    protected AStarNode(long g) {
        this.g = g;
    }

    /**
     * Getter for g
     * 
     * @return g
     */
    public long g() {
        return g;
    }

    /**
     * Gets the heuristic, and calculates it if it hasn't been already
     * 
     * @return the expected weight of future steps
     */
    public long h() {
        if (h == null) {
            h = calculateH();
        }
        return h;
    }

    /**
     * The total estimated weight of this path.
     * 
     * @return the total estimated weight of this path
     */
    public long f() {
        return g + h();
    }

    /**
     * Calculates the heuristic value.
     * 
     * @return the heuristic value
     */
    public abstract long calculateH();

    /**
     * Gets a list of all potential next steps, or neighbors in the state graph.
     * 
     * @return a list of next nodes
     */
    public abstract Set<AStarNode> neighbors();

    /**
     * Whether the node represents a complete path.
     * 
     * @return whether the node represents a complete path
     */
    public boolean isComplete() {
        return h() == 0;
    }

    @Override
    public int compareTo(AStarNode other) {
        return Long.compare(f(), other.f());
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof AStarNode other) {
            return f() == other.f();
        }
        return false;
    }

    @Override
    public abstract int hashCode();
}