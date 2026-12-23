package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;

/**
 * A disjoint set
 * 
 * @author Henry Anderson
 * @version 1.0
 */
public class DisjointSet<T> {
    /**
     * An assignment of each element within a set to a parent
     */
    private final HashMap<T, T> parents = new HashMap<>();
    /**
     * The size of each set, identified by the parent
     */
    private final HashMap<T, Integer> sizes = new HashMap<>();

    /**
     * Finds the parent of the set the given item is in
     * 
     * @param a the item's set to check
     * @return the parent of the set the item is in,
     *         or null if it's not in a set
     */
    public T find(T a) {
        if (!parents.containsKey(a)) {
            return null;
        }
        while (!parents.get(a).equals(a)) {
            a = parents.get(a);
        }
        return a;
    }

    /**
     * Adds an object as a new set
     * 
     * @param a the object to add
     */
    public void add(T a) {
        if (!parents.containsKey(a)) {
            parents.put(a, a);
            sizes.put(a, 1);
        }
    }

    /**
     * Combines two sets into one
     * 
     * @param a the first object
     * @param b the second object
     */
    public void union(T a, T b) {
        if (!parents.containsKey(a)) {
            add(a);
        }
        if (!parents.containsKey(b)) {
            add(b);
        }
        T aRoot = find(a);
        T bRoot = find(b);
        if (!aRoot.equals(bRoot)) {
            parents.put(aRoot, bRoot);
            sizes.put(bRoot, sizes.get(aRoot) + sizes.get(bRoot));
            sizes.remove(aRoot);
        }
    }

    /**
     * Finds whether two objects are in the same set
     * 
     * @param a the first object
     * @param b the second object
     * @return whether the objects are in the same set
     */
    public boolean connected(T a, T b) {
        T aRoot = find(a);
        T bRoot = find(b);
        return aRoot.equals(bRoot) && !(aRoot == null || bRoot == null);
    }

    /**
     * Returns the number of sets
     * 
     * @return the number of sets
     */
    public int size() {
        return sizes.size();
    }

    /**
     * Returns the size of a given set
     * 
     * @param a the object whose set to find the size of
     * @return the size of the set
     */
    public int setSize(T a) {
        return sizes.get(find(a));
    }

    /**
     * Returns the total number of objects in the disjoint set
     * 
     * @return the total number of objects
     */
    public int totalSize() {
        return parents.size();
    }

    /**
     * Returns whether the disjoint set contains the given object
     * 
     * @param a the object to check for
     * @return whether the disjoint set contains the given object
     */
    public boolean contains(T a) {
        return parents.containsKey(a);
    }

    /**
     * Returns the sizes of all of the sets in descending order
     * 
     * @return the list of sizes in descending order
     */
    public List<Integer> orderedSizes() {
        ArrayList<Integer> orderedSizes = new ArrayList<>();
        HashSet<T> added = new HashSet<>();

        for (Entry<T, Integer> entry : sizes.entrySet()) {
            boolean unjoined = true;
            for (T add : added) {
                if (connected(add, entry.getKey())) {
                    unjoined = false;
                    break;
                }
            }
            if (unjoined) {
                orderedSizes.add(entry.getValue());
                added.add(entry.getKey());
            }
        }

        orderedSizes.sort(Collections.reverseOrder());
        return orderedSizes;
    }
}