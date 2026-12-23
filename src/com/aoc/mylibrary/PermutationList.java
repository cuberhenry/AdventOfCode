package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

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
     * Gets an iterator over the permutations of the master list
     */
    public Iterator<List<E>> iterator() {
        // The list of all permutations
        List<List<E>> permutations = new ArrayList<>();
        // Create an empty list and add the first item from the master
        permutations.add(new ArrayList<>());
        permutations.getFirst().add(list.getFirst());

        // Loop through each subsequent item in the list
        for (int i = 1; i < list.size(); ++i) {
            List<List<E>> newPerms = new ArrayList<>();

            // Loop through each permutation in reverse order
            for (int j = permutations.size() - 1; j >= 0; --j) {
                // Loop through each position in the permutation
                for (int k = permutations.get(j).size(); k >= 0; --k) {
                    // Create a new permutation adding the item at that index
                    ArrayList<E> newPerm = new ArrayList<>(permutations.get(j));
                    newPerm.add(k, list.get(i));
                    newPerms.add(newPerm);
                }
            }

            permutations = newPerms;
        }

        return permutations.iterator();
    }
}