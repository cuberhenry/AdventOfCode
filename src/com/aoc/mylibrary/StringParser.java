package com.aoc.mylibrary;

public class StringParser {
    private int index;
    private final String string;

    public StringParser(String string) {
        this.string = string;
        index = 0;
    }

    public char peek() {
        return string.charAt(index);
    }

    public char next() {
        return string.charAt(index++);
    }
}