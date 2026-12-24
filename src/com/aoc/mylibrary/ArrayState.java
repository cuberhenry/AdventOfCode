package com.aoc.mylibrary;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

/**
 * A hashable representation of an array, primarily used for
 * 2+ dimension positions
 * 
 * @author Henry Anderson
 * @version 1.0
 */
public class ArrayState implements Comparable<ArrayState> {
    /**
     * The array to be stored and hashed
     */
    private final int[] array;

    /**
     * A constructor with the array
     */
    public ArrayState(int... a) {
        array = a.clone();
    }

    /**
     * Gets a clone of the array so it can't change
     * 
     * @return a clone of the state's array
     */
    public int[] getArray() {
        return array.clone();
    }

    public int get(int i) {
        return array[i];
    }

    /**
     * Gets a new state of a subarray starting at an index
     * 
     * @param index the index to start the new array at
     * @return the subarray
     */
    public ArrayState subState(int index) {
        int[] subArray = new int[Math.max(0, array.length - index)];
        for (int i = 0; i < subArray.length; ++i) {
            subArray[i] = array[i + index];
        }
        return new ArrayState(subArray);
    }

    /**
     * Compares two arrays
     * 
     * @param other the array to compare against
     * @return 0 if the arrays are identical;
     *         -1 if this array is less than other;
     *         1 if this array is greater than other
     * @see java.lang.Comparable#compareTo(java.lang.Object)
     */
    @Override
    public int compareTo(ArrayState other) {
        int[] otherArray = other.getArray();
        for (int i = 0; i < Math.min(array.length, otherArray.length); ++i) {
            if (array[i] < otherArray[i]) {
                return -1;
            }
            if (array[i] > otherArray[i]) {
                return 1;
            }
        }
        return Integer.compare(array.length, otherArray.length);
    }

    /**
     * Checks whether two arrays are equal
     * 
     * @param o the object to compare with
     * @return whether the incoming array is the same as this array
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return Arrays.equals(array, ((ArrayState) o).getArray());
    }

    /**
     * Gets the hash of the array
     * 
     * @return the hash code of the array
     */
    @Override
    public int hashCode() {
        return Arrays.hashCode(array);
    }

    /**
     * Gets the Manhattan distance between this and another <code>ArrayState</code>
     * 
     * @param other the other <code>ArrayState</code>
     * @return the Manhattan distance between this and the other
     */
    public int distance(ArrayState other) {
        return distance(other.getArray());
    }

    /**
     * Gets the Manhattan distance between this array and another array
     * 
     * @param other the other array
     * @return the Manhattan distance between this and the other
     */
    public int distance(int[] other) {
        int distance = 0;
        for (int i = 0; i < array.length; ++i) {
            distance += Math.abs(array[i] - other[i]);
        }
        return distance;
    }

    public Set<ArrayState> getAdjacent() {
        return getAdjacent(2);
    }

    public Set<ArrayState> getAdjacent(int dim) {
        return getAdjacent(dim, false);
    }

    public Set<ArrayState> getAdjacent(boolean diag) {
        return getAdjacent(2, diag);
    }

    public Set<ArrayState> getAdjacent(int dimensions,
            boolean diagonal) {
        HashSet<ArrayState> list = new HashSet<>();

        int max = (int) Math.pow(3, dimensions);
        for (int i = 0; i < max; ++i) {
            if (i == max / 2 || !diagonal && 1162261467 % Math.abs(max / 2 - i) != 0) {
                continue;
            }
            int[] newPoint = getArray();
            int num = i;
            for (int j = 0; j < newPoint.length; ++j) {
                newPoint[j] += num % 3 - 1;
                num /= 3;
            }
            list.add(new ArrayState(newPoint));
        }

        return list;
    }

    public boolean inBounds(int... bounds) {
        for (int i = 0; i < Math.min(bounds.length, array.length); ++i) {
            if (array[i] < 0 || array[i] > bounds[i] - 1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns the array as a String
     * 
     * @return the string representation of the array
     */
    public String toString() {
        return Arrays.toString(array);
    }

    public static final Comparator<ArrayState> readingOrder = (a, b) -> {
        int[] aArray = a.getArray();
        int[] bArray = b.getArray();
        for (int i = aArray.length - 1; i >= 0; --i) {
            if (aArray[i] < bArray[i]) {
                return -1;
            }
            if (aArray[i] > bArray[i]) {
                return 1;
            }
        }
        return 0;
    };
}