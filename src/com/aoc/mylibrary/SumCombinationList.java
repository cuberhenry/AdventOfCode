package com.aoc.mylibrary;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * An iterable list of combinations that add up to a certain amount.
 */
public class SumCombinationList implements Iterable<ArrayState> {
    /**
     * The current values.
     */
    private final int[] items;
    /**
     * The total that all items in the combination should add to.
     */
    private final int sum;
    /**
     * The next state to iterate over.
     */
    private ArrayState nextState;

    /**
     * Constructor.
     * 
     * @param sum   the total that all items should add to for every combination
     * @param count the number of items
     */
    public SumCombinationList(int sum, int count) {
        items = new int[count];
        items[count - 1] = sum;
        this.sum = sum;
        nextState = new ArrayState(items);
    }

    /**
     * Returns an iterator over the count subsets of the items.
     * 
     * @return an iterator over the count subsets of the items
     */
    public Iterator<ArrayState> iterator() {
        return new SumCombinationIterator();
    }

    /**
     * An iterator over the all the combinations.
     */
    private class SumCombinationIterator implements Iterator<ArrayState> {
        /**
         * Gets whether there's another combination to iterate over.
         * 
         * @return whether there's another combination to iterate over
         */
        public boolean hasNext() {
            return nextState != null;
        }

        /**
         * Gets the next combination to iterate over.
         * 
         * @return a unique combination
         */
        public ArrayState next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            ArrayState thisState = nextState;
            if (items[0] == sum) {
                nextState = null;
            } else {
                int index = items.length - 1;
                while (items[index] == 0) {
                    --index;
                }
                ++items[index - 1];
                --items[index];
                if (index != items.length - 1) {
                    items[items.length - 1] = items[index];
                    items[index] = 0;
                }
                nextState = new ArrayState(items);
            }
            return thisState;
        }
    }
}