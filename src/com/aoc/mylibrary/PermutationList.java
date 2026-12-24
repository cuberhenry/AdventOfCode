package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * An iterable list of permutations of a list
 */
public class PermutationList<E> implements Iterable<List<E>> {
    /**
     * The master list of items
     */
    private final List<E> list;

    /**
     * Empty constructor that creates an empty list
     */
    public PermutationList() {
        list = new ArrayList<>();
    }

    /**
     * Constructor that converts an array to a list
     */
    public PermutationList(E[] array) {
        list = Arrays.asList(array);
    }

    /**
     * Constructor that takes in a list
     */
    public PermutationList(List<E> list) {
        this.list = list;
    }

    /**
     * Adds an item to the list
     * 
     * @param item the item to add to the list
     */
    public void add(E item) {
        list.add(item);
    }

    /**
     * Adds an item to the list at a given index
     * 
     * @param index the index at which to add the item
     * @param item  the item to add to the list
     */
    public void add(int index, E item) {
        list.add(index, item);
    }

    /**
     * Returns whether the list contains an item
     * 
     * @param item the item to check for
     * @return whether the item is in the list
     */
    public boolean contains(E item) {
        return list.contains(item);
    }

    /**
     * Returns the size of the list
     * 
     * @return the size of the list
     */
    public int size() {
        return list.size();
    }

    /**
     * Gets the item at the given index
     * 
     * @param index the index to retrieve
     * @return the item at the given index
     */
    public E get(int index) {
        return list.get(index);
    }

    /**
     * Gets the index of a given item
     * 
     * @param item the item to get the index of
     * @return the index of the given item
     */
    public int indexOf(E item) {
        return list.indexOf(item);
    }

    /**
     * Returns an iterator over the subsets of the master list.
     * 
     * @return an iterator over the subsets of the master list
     */
    public Iterator<List<E>> iterator() {
        return new PermutationIterator();
    }

    /**
     * An iterator over the subsets of the list.
     */
    private class PermutationIterator implements Iterator<List<E>> {
        /**
         * The current index.
         */
        int[] indeces = new int[list.size()];

        private PermutationIterator() {
            for (int i = 0; i < indeces.length; ++i) {
                indeces[i] = i;
            }
        }

        /**
         * Gets whether there's another permutation to iterate over.
         * 
         * @return whether there's another permutation to iterate over
         */
        public boolean hasNext() {
            return Library.max(indeces) != 0;
        }

        /**
         * Gets the next permutation to iterate over.
         * 
         * @return a unique permutation of the master list
         */
        public List<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            List<E> copy = new ArrayList<>(list);
            List<E> permutation = new ArrayList<>();
            for (int i = indeces.length - 1; i >= 0; --i) {
                permutation.add(copy.remove(indeces[i]));
            }

            int index = indeces.length - 1;
            while (indeces[index] == 0) {
                indeces[index] = index;
                --index;
            }
            --indeces[index];

            return permutation;
        }
    }
}