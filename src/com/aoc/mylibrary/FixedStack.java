package com.aoc.mylibrary;

import java.util.Stack;

/**
 * A stack with a fixed size
 * 
 * @author Henry Anderson
 * @version 1.0
 */
public class FixedStack<T> extends Stack<T> {
    /**
     * The maximum size of the stack
     */
    private final int capacity;

    /**
     * Constructor with a given capacity.
     */
    public FixedStack(int capacity) {
        super();
        this.capacity = capacity;
    }

    /**
     * Gets the capacity of the stack.
     * 
     * @return the stack's capacity
     */
    @Override
    public synchronized int capacity() {
        return capacity;
    }

    /**
     * Adds a new element to the stack if not full.
     * 
     * @param element the element to be added
     * @return <code>true</code> if an element was added;
     *         <code>false</code> otherwise
     */
    @Override
    public synchronized T push(T element) {
        if (full()) {
            return null;
        }
        return super.push(element);
    }

    /**
     * Retrieves the top element from the stack.
     * 
     * @return the top element of the stack, or <code>null</code> if empty
     */
    @Override
    public synchronized T peek() {
        if (empty()) {
            return null;
        }
        return super.peek();
    }

    /**
     * Removes the top element from the stack.
     * 
     * @return the top element of the stack, or <code>null</code> if empty
     */
    @Override
    public synchronized T pop() {
        if (empty()) {
            return null;
        }
        return super.pop();
    }

    /**
     * Returns whether the stack is full.
     * 
     * @return whether size equals capacity
     */
    public boolean full() {
        return size() == capacity;
    }

    /**
     * Returns whether all elements in the stack are the same.
     * 
     * @return whether all elements in the stack are the same
     */
    public boolean uniform() {
        for (int i = 1; i < size(); ++i) {
            if (!get(i).equals(get(0))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public synchronized boolean equals(Object other) {
        return super.equals(other);
    }

    @Override
    public synchronized int hashCode() {
        return super.hashCode();
    }
}