package com.aoc.mylibrary;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

/**
 * An iterable list of subsets of a list
 */
public class SubsetList<E> implements Iterable<List<E>> {
    /**
     * The master list of items
     */
    final private List<E> list;

    /**
     * Empty constructor that creates an empty list
     */
    public SubsetList(){
        list = new ArrayList<>();
    }

    /**
     * Constructor that takes in a starting list
     */
    public SubsetList(List<E> l){
        list = l;
    }

    /**
     * Adds an item to the list
     * 
     * @param item the item to add to the list
     */
    public void add(E item){
        list.add(item);
    }

    /**
     * Returns the size of the list
     * 
     * @return the size of the master list
     */
    public int size(){
        return list.size();
    }

    /**
     * Returns an iterator over the subsets of the master list
     * 
     * @return an iterator over the subsets of the master list
     */
    public Iterator<List<E>> iterator() {
        return new SubsetIterator();
    }
    
    /**
     * An iterator over the subsets of the list, in an indeterminate order
     */
    private class SubsetIterator implements Iterator<List<E>> {
        /**
         * The current index
         */
        private int index = 0;

        /**
         * Gets whether there's another subset to iterate over
         * 
         * @return whether there's another subset to iterate over
         */
        public boolean hasNext(){
            return index != (int)Math.pow(2,list.size());
        }

        /**
         * Gets the next subset to iterate over
         * 
         * @return a unique subset of the master list
         */
        public List<E> next(){
            List<E> subset = new ArrayList<>();
            for (int i=0; i<list.size(); ++i){
                if (index / (int)Math.pow(2,i) % 2 == 1){
                    subset.add(list.get(i));
                }
            }
            ++index;
            return subset;
        }
    }
}