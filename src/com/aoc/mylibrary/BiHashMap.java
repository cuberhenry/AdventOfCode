package com.aoc.mylibrary;

import java.util.HashMap;

/**
 * A bidirectional hashmap
 * 
 * @author Henry Anderson
 * @version 1.0
 */
public class BiHashMap<T, E> {
    /**
     * Key to Value hashmap
     */
    private final HashMap<T, E> forward = new HashMap<>();
    /**
     * Value to Key hashmap
     */
    private final HashMap<E, T> backward = new HashMap<>();

    /**
     * Adds a new key-value pair to the map
     * 
     * @param key   the key
     * @param value the value
     */
    public void put(T key, E value) {
        if (forward.containsKey(key)) {
            backward.remove(forward.get(key));
        }
        if (backward.containsKey(value) && backward.get(value) != key) {
            forward.remove(backward.get(value));
        }

        forward.put(key, value);
        backward.put(value, key);
    }

    /**
     * Checks if the map contains a key.
     * 
     * @param key the key to check for
     * @return whether the map contains the key
     */
    public boolean containsKey(T key) {
        return forward.containsKey(key);
    }

    /**
     * Checks if the map contains a value.
     * 
     * @param value the value to check for
     * @return whether the map contains the value
     */
    public boolean containsValue(E value) {
        return backward.containsKey(value);
    }

    /**
     * Gets the value from a given key.
     * 
     * @param key the key to check
     * @return the value associated with the key
     */
    public E get(T key) {
        return forward.get(key);
    }

    /**
     * Gets the key from a given value.
     * 
     * @param value the value to check
     * @return the key associated with the value
     */
    public T getReverse(E value) {
        return backward.get(value);
    }

    /**
     * Gets the size of the map.
     * 
     * @return the number of key-value pairs in the map
     */
    public int size() {
        return forward.size();
    }
}