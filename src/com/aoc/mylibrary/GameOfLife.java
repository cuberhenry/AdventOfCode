package com.aoc.mylibrary;

import java.util.HashSet;
import java.util.ArrayList;

/**
 * A class that simulates the Game of Life
 */
public class GameOfLife {
    /**
     * A list of every cell that's alive
     */
    private HashSet<ArrayState> alive;
    /**
     * The bounds of alive cells
     */
    private ArrayList<int[]> bounds = new ArrayList<>();
    /**
     * The set of neighbor counts that initiate a cell to become alive from dead
     */
    private HashSet<Integer> create = new HashSet<>();
    /**
     * The set of neighbor counts that persist a cell to continue being alive
     */
    private HashSet<Integer> persist = new HashSet<>();

    /**
     * Whether the game of life can expand beyond the initial bounds
     */
    private boolean expand = true;

    /**
     * A constructor copying the state of another <code>GameOfLife</code> object
     * 
     * @param other the object to copy
     */
    public GameOfLife(GameOfLife other){
        alive = other.getAlive();
        bounds = other.getBounds();
        create = other.getCreate();
        persist = other.getPersist();
        expand = other.getExpand();
    }

    /**
     * A constructor containing only the dimensions of the game
     * 
     * @param dims the dimensions of the game
     */
    public GameOfLife(int dims){
        alive = new HashSet<>();
        for (int i=0; i<dims; ++i){
            bounds.add(new int[] {Integer.MAX_VALUE,Integer.MIN_VALUE});
        }
    }

    /**
     * A constructor with initial living cells
     * 
     * @param a the set of living cells
     * @param dims the dimensions of the game
     */
    public GameOfLife(HashSet<ArrayState> a, int dims){
        this(dims);
        alive = a;
    }

    /**
     * Gets the set of living cells
     * 
     * @return the set of living cells
     */
    public HashSet<ArrayState> getAlive(){
        return alive;
    }

    /**
     * Gets the list of bounds
     * 
     * @return the list of bounds
     */
    public ArrayList<int[]> getBounds(){
        return bounds;
    }

    /**
     * Gets the set of neighbor counts for creating
     * 
     * @return the neighbor counts for creating
     */
    public HashSet<Integer> getCreate(){
        return create;
    }

    /**
     * Gets the set of neighbor counts for persisting
     * 
     * @return the neighbor counts for persisting
     */
    public HashSet<Integer> getPersist(){
        return persist;
    }

    /**
     * Gets whether the game can expand
     * 
     * @return whether the game can expand
     */
    public boolean getExpand(){
        return expand;
    }

    /**
     * Gets the count of how many cells are alive
     * 
     * @return the count of how many cells are alive
     */
    public int size(){
        return alive.size();
    }

    /**
     * Sets whether the game can expand
     * 
     * @param e whether the game can expand
     */
    public void setExpand(boolean e){
        expand = e;
    }

    /**
     * Adds a new living cell
     * 
     * @param a the cell to make alive
     */
    public void add(ArrayState a){
        alive.add(a);
        int[] array = a.getArray();
        for (int i=0; i<array.length; ++i){
            bounds.get(i)[0] = Math.min(bounds.get(i)[0],array[i]);
            bounds.get(i)[1] = Math.max(bounds.get(i)[1],array[i]);
        }
    }

    /**
     * Adds a new living cell using an array
     * 
     * @param a the array to convert into a cell
     */
    public void add(int[] a){
        add(new ArrayState(a));
    }

    /**
     * Adds a new neighbor count for creating
     * 
     * @param n the neighbor count for creating
     */
    public void addCreate(int n){
        create.add(n);
    }

    /**
     * Adds a new neighbor count for persisting
     * 
     * @param n the neighbor count for persisting
     */
    public void addPersist(int n){
        persist.add(n);
    }

    /**
     * Moves the game of life forward one step
     */
    public void step(){
        HashSet<ArrayState> newState = new HashSet<>();
        ArrayList<int[]> newBounds = new ArrayList<>();
        int[] currPoint = new int[bounds.size()];
        for (int i=0; i<bounds.size(); ++i){
            newBounds.add(new int[] {Integer.MAX_VALUE,Integer.MIN_VALUE});
            currPoint[i] = bounds.get(i)[0];
            if (expand){
                --currPoint[i];
            }
        }

        while (true){
            int neighbors = 0;
            int max = (int)Math.pow(3,currPoint.length);
            for (int i=0; i<max; ++i){
                if (i == max / 2){
                    continue;
                }
                int[] newPoint = currPoint.clone();
                int num = i;
                for (int j=0; j<newPoint.length; ++j){
                    newPoint[j] += num % 3 - 1;
                    num /= 3;
                }

                if (alive.contains(new ArrayState(newPoint))){
                    ++neighbors;
                }
            }

            ArrayState thisState = new ArrayState(currPoint.clone());
            boolean current = alive.contains(thisState);
            if (current && persist.contains(neighbors) || !current && create.contains(neighbors)){
                newState.add(thisState);
                for (int i=0; i<currPoint.length; ++i){
                    newBounds.get(i)[0] = Math.min(newBounds.get(i)[0],currPoint[i]);
                    newBounds.get(i)[1] = Math.max(newBounds.get(i)[1],currPoint[i]);
                }
            }

            int index = 0;
            while (index < currPoint.length && (expand ? (currPoint[index] > bounds.get(index)[1]) : (currPoint[index] == bounds.get(index)[1]))){
                currPoint[index] = bounds.get(index)[0];
                if (expand){
                    --currPoint[index];
                }
                ++index;
            }

            if (index == currPoint.length){
                break;
            }


            ++currPoint[index];
        }

        alive = newState;
        bounds = newBounds;
    }
}