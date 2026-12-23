package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * An iterable list of subsets of a list.
 */
public class SubsetList<E> implements Iterable<List<E>> {
    /**
     * The master list of items.
     */
    private final List<E> list;

    /**
     * Empty constructor that creates an empty list.
     */
    public SubsetList() {
        list = new ArrayList<>();
    }

    /**
     * Constructor that takes in a starting list.
     * 
     * @param l a list containing items to add to this SubsetList
     */
    public SubsetList(List<E> l) {
        list = l;
    }

    /**
     * Constructor that takes in a starting array.
     * 
     * @param l an array containing items to add to this SubsetList
     */
    public SubsetList(E[] l) {
        list = Arrays.asList(l);
    }

    /**
     * Adds an item to the list.
     * 
     * @param item the item to add to the list
     */
    public void add(E item) {
        list.add(item);
    }

    /**
     * Returns the size of the list.
     * 
     * @return the size of the master list
     */
    public int size() {
        return list.size();
    }

    /**
     * Returns an iterator over the subsets of the master list.
     * 
     * @return an iterator over the subsets of the master list
     */
    public Iterator<List<E>> iterator() {
        return new SubsetIterator();
    }

    /**
     * An iterator over the subsets of the list.
     */
    private class SubsetIterator implements Iterator<List<E>> {
        /**
         * The current index.
         */
        private int index = 0;

        /**
         * Gets whether there's another subset to iterate over.
         * 
         * @return whether there's another subset to iterate over
         */
        public boolean hasNext() {
            return index != (1 << list.size());
        }

        /**
         * Gets the next subset to iterate over.
         * 
         * @return a unique subset of the master list
         */
        public List<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            List<E> subset = new ArrayList<>();
            for (int i = 0; i < list.size(); ++i) {
                if ((index & 1 << i) != 0) {
                    subset.add(list.get(i));
                }
            }
            ++index;
            return subset;
        }
    }
}