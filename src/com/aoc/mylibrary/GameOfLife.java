package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A class that simulates the Game of Life.
 */
public class GameOfLife {
    /**
     * A list of every cell that's alive.
     */
    private Set<ArrayState> alive = new HashSet<>();
    /**
     * The bounds of the game for each dimension.
     */
    private List<int[]> bounds = new ArrayList<>();
    /**
     * The set of neighbor counts that initiate a cell to become alive from dead.
     */
    private Set<Integer> create = new HashSet<>();
    /**
     * The set of neighbor counts that persist a cell to continue being alive.
     */
    private Set<Integer> persist = new HashSet<>();

    /**
     * Whether the game of life can expand beyond the initial bounds.
     */
    private boolean expand = true;
    /**
     * Whether cells should count diagonal cells when counting neighbors.
     */
    private boolean diagonal = true;

    /**
     * A constructor copying the state of another <code>GameOfLife</code> object.
     * 
     * @param other the object to copy
     */
    public GameOfLife(GameOfLife other) {
        alive = other.getAlive();
        bounds = other.getBounds();
        create = other.getCreate();
        persist = other.getPersist();
        expand = other.getExpand();
        diagonal = other.getDiagonal();
    }

    public GameOfLife(List<int[]> bounds) {
        this.bounds = bounds;
    }

    /**
     * A constructor containing only the number of dimensions of the game.
     * 
     * @param dims the dimensions of the game
     */
    public GameOfLife(int dims) {
        for (int i = 0; i < dims; ++i) {
            bounds.add(new int[] { Integer.MAX_VALUE, Integer.MIN_VALUE });
        }
    }

    /**
     * A constructor with initial living cells.
     * 
     * @param a    the set of living cells
     * @param dims the dimensions of the game
     */
    public GameOfLife(Set<ArrayState> a, int dims) {
        this(dims);
        alive = a;
    }

    /**
     * Gets the set of living cells.
     * 
     * @return the set of living cells
     */
    public Set<ArrayState> getAlive() {
        return new HashSet<>(alive);
    }

    /**
     * Gets the list of bounds.
     * 
     * @return the list of bounds
     */
    public List<int[]> getBounds() {
        List<int[]> copy = new ArrayList<>();
        for (int[] dimension : bounds) {
            copy.add(dimension.clone());
        }
        return copy;
    }

    /**
     * Gets the set of neighbor counts for creating.
     * 
     * @return the neighbor counts for creating
     */
    public Set<Integer> getCreate() {
        return new HashSet<>(create);
    }

    /**
     * Gets the set of neighbor counts for persisting.
     * 
     * @return the neighbor counts for persisting
     */
    public Set<Integer> getPersist() {
        return new HashSet<>(persist);
    }

    /**
     * Gets whether the game can expand.
     * 
     * @return whether the game can expand
     */
    public boolean getExpand() {
        return expand;
    }

    /**
     * Gets whether cells should count diagonal cells as neighbors.
     * 
     * @return whether cells should count diagonal cells as neighbors
     */
    public boolean getDiagonal() {
        return diagonal;
    }

    /**
     * Gets the count of how many cells are alive.
     * 
     * @return the count of how many cells are alive
     */
    public int size() {
        return alive.size();
    }

    /**
     * Sets whether the game can expand.
     * 
     * @param e whether the game can expand
     */
    public void setExpand(boolean e) {
        expand = e;
    }

    /**
     * Sets whether cells should count diagonal cells as neighbors.
     * 
     * @param d whether cells should count diagonal cells as neighbors
     */
    public void setDiagonal(boolean d) {
        diagonal = d;
    }

    /**
     * Adds a new living cell.
     * 
     * @param a the cell to make alive
     */
    public void add(ArrayState a) {
        alive.add(a);
        int[] array = a.getArray();
        for (int i = 0; i < array.length; ++i) {
            bounds.get(i)[0] = Math.min(bounds.get(i)[0], array[i]);
            bounds.get(i)[1] = Math.max(bounds.get(i)[1], array[i]);
        }
    }

    /**
     * Adds a new living cell using an array.
     * 
     * @param a the array to convert into a cell
     */
    public void add(int[] a) {
        add(new ArrayState(a));
    }

    public void importArray(char[] array) {
        importArray(array, '#');
    }

    public void importArray(char[] array, char alive) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] == alive) {
                int[] pos = new int[bounds.size()];
                pos[0] = i;
                add(pos);
            }
        }
    }

    /**
     * Adds living cells based on a grid.
     * 
     * @param grid the grid of cells
     */
    public void importGrid(char[][] grid) {
        importGrid(grid, '#');
    }

    /**
     * Adds living cells based on a grid.
     * 
     * @param grid  the grid of cells
     * @param alive the character denoting a living cell
     */
    public void importGrid(char[][] grid, char alive) {
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                if (grid[i][j] == alive) {
                    int[] pos = new int[bounds.size()];
                    pos[0] = j;
                    pos[1] = i;
                    add(pos);
                }
            }
        }
    }

    /**
     * Adds a new neighbor count for creating.
     * 
     * @param n the neighbor count for creating
     */
    public void addCreate(int n) {
        create.add(n);
    }

    /**
     * Adds a new neighbor count for persisting.
     * 
     * @param n the neighbor count for persisting
     */
    public void addPersist(int n) {
        persist.add(n);
    }

    /**
     * Moves the game of life forward one step.
     */
    public void step() {
        HashSet<ArrayState> newAlive = new HashSet<>();
        ArrayList<int[]> newBounds = new ArrayList<>();
        int[] currPoint = new int[bounds.size()];
        for (int i = 0; i < bounds.size(); ++i) {
            newBounds.add(new int[] { Integer.MAX_VALUE, Integer.MIN_VALUE });
            currPoint[i] = bounds.get(i)[0];
            if (expand) {
                --currPoint[i];
            }
        }

        while (true) {
            ArrayState thisState = new ArrayState(currPoint);

            boolean current = alive.contains(thisState);
            Set<ArrayState> neighbors = thisState.getAdjacent(currPoint.length, diagonal);
            neighbors.retainAll(alive);
            int neighborCount = neighbors.size();

            if (current && persist.contains(neighborCount)
                    || !current && create.contains(neighborCount)) {
                newAlive.add(thisState);
                if (expand) {
                    for (int i = 0; i < currPoint.length; ++i) {
                        newBounds.get(i)[0] = Math.min(newBounds.get(i)[0], currPoint[i]);
                        newBounds.get(i)[1] = Math.max(newBounds.get(i)[1], currPoint[i]);
                    }
                }
            }

            int index = 0;
            while (index < currPoint.length && (expand ? (currPoint[index] > bounds.get(index)[1])
                    : (currPoint[index] == bounds.get(index)[1]))) {
                currPoint[index] = bounds.get(index)[0];
                if (expand) {
                    --currPoint[index];
                }
                ++index;
            }

            if (index == currPoint.length) {
                break;
            }

            ++currPoint[index];
        }

        alive = newAlive;
        if (expand) {
            bounds = newBounds;
        }
    }

    @Override
    public String toString() {
        ArrayList<ArrayState> list = new ArrayList<>(alive);
        list.sort(null);
        return list.toString();
    }

    /**
     * Prints the board out (for debugging only).
     */
    public void print() {
        for (int i = bounds.getFirst()[0]; i <= bounds.getFirst()[1]; ++i) {
            for (int j = bounds.getLast()[0]; j <= bounds.getLast()[1]; ++j) {
                if (alive.contains(new ArrayState(j, i))) {
                    System.out.print('#');
                } else {
                    System.out.print('.');
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}