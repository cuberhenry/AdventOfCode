package com.aoc.mylibrary;

/**
 * A <code>Long</code> object that is guaranteed to be unique
 */
public class UniqueLong {
    /**
     * The value of the long
     */
    private final long value;

    /**
     * A constructor with the <code>long</code> primitive
     */
    public UniqueLong(long v) {
        value = v;
    }

    /**
     * Gets the <code>long</code> value
     * 
     * @return the <code>long</code>
     */
    public long getValue() {
        return value;
    }
}