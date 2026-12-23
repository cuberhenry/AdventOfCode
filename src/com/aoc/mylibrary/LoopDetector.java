package com.aoc.mylibrary;

public class LoopDetector<T> {
    private final BiHashMap<T, Integer> indexes = new BiHashMap<>();

    private int loopStart;
    private int loopSize;

    public boolean add(T state) {
        if (loopStart != 0) {
            return true;
        }

        if (indexes.containsKey(state)) {
            loopStart = indexes.get(state);
            loopSize = indexes.size() - loopStart;
            return true;
        }

        indexes.put(state, indexes.size());
        return false;
    }

    public T get(int index) {
        if (indexes.containsValue(index)) {
            return indexes.getReverse(index);
        }

        return indexes.getReverse(index - (index - loopStart) / loopSize * loopSize);
    }
}