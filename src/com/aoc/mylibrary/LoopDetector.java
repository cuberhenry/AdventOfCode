package com.aoc.mylibrary;

public class LoopDetector<T> {
    private final BiHashMap<T, Integer> indexes = new BiHashMap<>();
    private T loopRestartState;

    private int loopStart;
    private int loopSize;

    public boolean add(T state) {
        if (loopStart != 0) {
            return true;
        }

        if (indexes.containsKey(state)) {
            loopStart = indexes.get(state);
            loopSize = indexes.size() - loopStart;
            loopRestartState = state;
            return true;
        }

        indexes.put(state, indexes.size());
        return false;
    }

    public T get(long index) {
        return indexes.getReverse((int) (index - (index - loopStart) / loopSize * loopSize));
    }

    public T get(int index) {
        if (indexes.containsValue(index)) {
            return indexes.getReverse(index);
        }

        return indexes.getReverse(index - (index - loopStart) / loopSize * loopSize);
    }

    public int getLoopStart() {
        return loopStart;
    }

    public T getLoopStartState() {
        return get(loopStart);
    }

    public int getLoopSize() {
        return loopSize;
    }

    public T getLoopRestartState() {
        return loopRestartState;
    }

    public int getLoopRestart() {
        return loopStart + loopSize;
    }
}