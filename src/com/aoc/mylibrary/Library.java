package com.aoc.mylibrary;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.math.BigInteger;
import java.security.MessageDigest;

/**
 * A container for many useful functions for completing
 * <a href="https://adventofcode.com/">Advent Of Code</a>
 * puzzles.
 */

public class Library {
    // ==============================
    // Input Parsers
    // ==============================
    /**
     * The file to be read if no file name is provided.
     */
    private static final String DEFAULT_INPUT_FILE = "input.txt";

    /**
     * Gets a {@code Scanner} pointed at the input file.
     * 
     * @param args the args from running the {@code java} command
     * @return a {@code Scanner} pointed at the input file
     */
    public static Scanner getScanner(String[] args) {
        try {
            return (new Scanner(new File(args.length == 0 ? DEFAULT_INPUT_FILE : args[0])));
        } catch (Exception e) {
            System.out.println("File not found");
            System.exit(1);
            return null;
        }
    }

    /**
     * Imports the input file as a trimmed {@code String}.
     * 
     * @param args the args from running the {@code java} command
     * @return the input file as a trimmed {@code String}
     */
    public static String getString(String[] args) {
        return getString(args, true);
    }

    /**
     * Imports the input file as a {@code String}.
     * 
     * @param args the args from running the {@code java} command
     * @param trim whether the {@code String} should have its whitespace trimmed
     * @return the input file as a {@code String}
     */
    public static String getString(String[] args, boolean trim) {
        try {
            String string = Files
                    .readString(Paths.get(args.length == 0 ? DEFAULT_INPUT_FILE : args[0]));
            if (trim) {
                return string.trim();
            }
            return string;
        } catch (Exception e) {
            System.out.println("File not found");
            System.exit(1);
            return null;
        }
    }

    /**
     * Imports the file as a {@code String[]} split on a given delimiter.
     * 
     * @param args  the args from running the {@code java} command
     * @param delim the delimiter to split the input file on
     * @return the input file as an array
     */
    public static String[] getStringArray(String[] args, String delim) {
        return getString(args).split(delim);
    }

    public static String[] getStringArray(String[] args) {
        return getStringArray(args, "\n");
    }

    public static String[][] getStringMatrix(String[] args) {
        return getStringMatrix(args, " ");
    }

    public static String[][] getStringMatrix(String[] args, String delim) {
        return getStringMatrix(args, "\n", delim);
    }

    public static String[][] getStringMatrix(String[] args, String delim1, String delim2) {
        String[] split = getString(args).split(delim1);
        String[][] matrix = new String[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = split[i].split(delim2);
        }
        return matrix;
    }

    public static int getInt(String[] args) {
        return Integer.parseInt(getString(args));
    }

    public static int[] getDigitArray(String[] args) {
        char[] chars = getCharArray(args);
        int[] array = new int[chars.length];
        for (int i = 0; i < chars.length; ++i) {
            array[i] = chars[i] - '0';
        }
        return array;
    }

    public static int[][] getDigitMatrix(String[] args) {
        char[][] chars = getCharMatrix(args);
        int[][] matrix = new int[chars.length][chars[0].length];
        for (int i = 0; i < chars.length; ++i) {
            for (int j = 0; j < chars.length; ++j) {
                matrix[i][j] = chars[i][j] - '0';
            }
        }
        return matrix;
    }

    public static int[] getIntArray(String[] args) {
        return getIntArray(args, "\\s");
    }

    public static int[] getIntArray(String[] args, String delim){
        return getIntArray(args, delim, 10);
    }

    public static int[] getIntArray(String[] args, int radix){
        return getIntArray(args, "\\s", radix);
    }

    public static int[] getIntArray(String[] args, String delim, int radix) {
        return intSplit(getString(args), delim, radix);
    }

    public static char[] getCharArray(String[] args) {
        return getString(args).toCharArray();
    }

    public static boolean[] getBooleanArray(String[] args, char match) {
        char[] input = getCharArray(args);
        boolean[] array = new boolean[input.length];
        for (int i = 0; i < input.length; ++i) {
            array[i] = input[i] == match;
        }
        return array;
    }

    public static char[][] getCharMatrix(String string) {
        String[] split = string.split("\n");
        char[][] grid = new char[split.length][];
        for (int i = 0; i < split.length; ++i) {
            grid[i] = split[i].toCharArray();
        }
        return grid;
    }

    public static char[][] getCharMatrix(String[] args) {
        return getCharMatrix(getString(args, false));
    }

    public static char[][][] getCharTensor(String[] args, String delim) {
        String input = getString(args);
        String[] outer = input.split(delim);
        char[][][] tensor = new char[outer.length][][];
        for (int i = 0; i < tensor.length; ++i) {
            String[] inner = outer[i].split("\n");
            tensor[i] = new char[inner.length][];
            for (int j = 0; j < inner.length; ++j) {
                tensor[i][j] = inner[j].toCharArray();
            }
        }
        return tensor;
    }

    public static int[][] getIntMatrix(String[] args) {
        char[][] chars = getCharMatrix(args);
        int[][] matrix = new int[chars.length][chars[0].length];
        for (int i = 0; i < chars.length; ++i) {
            for (int j = 0; j < chars[i].length; ++j) {
                matrix[i][j] = chars[i][j] - '0';
            }
        }
        return matrix;
    }

    public static int[][] getIntMatrix(String[] args, String delim) {
        return getIntMatrix(args, "\n", delim);
    }

    public static int[][] getIntMatrix(String[] args, String delim1, String delim2) {
        String[] split = getStringArray(args, delim1);
        int[][] matrix = new int[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = intSplit(split[i], delim2);
        }
        return matrix;
    }

    public static int[][][] getIntTensor(String[] args, String delim1, String delim2,
            String delim3) {
        String[][] split = getStringMatrix(args, delim1, delim2);
        int[][][] tensor = new int[split.length][split[0].length][];
        for (int i = 0; i < split.length; ++i) {
            for (int j = 0; j < split[i].length; ++j) {
                tensor[i][j] = intSplit(split[i][j], delim3);
            }
        }
        return tensor;
    }

    public static long[] getLongArray(String[] args) {
        return longSplit(getString(args), "\\s");
    }

    public static long[][] getLongMatrix(String[] args, String delim) {
        return getLongMatrix(args, "\n", delim);
    }

    public static long[][] getLongMatrix(String[] args, String delim1, String delim2) {
        String[] split = getStringArray(args, delim1);
        long[][] matrix = new long[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = longSplit(split[i], delim2);
        }
        return matrix;
    }

    public static ArrayList<ArrayState> getArrayStateList(String[] args) {
        ArrayList<ArrayState> states = new ArrayList<>();
        char[][] grid = getCharMatrix(args);
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                if (grid[i][j] == '#') {
                    states.add(new ArrayState(new int[] { j, i }));
                }
            }
        }
        return states;
    }

    public static IntCode getIntCode(String[] args) {
        return new IntCode(getString(args));
    }

    // ==============================
    // Printing Answers
    // ==============================
    public static void print(long part1, long part2, String name) {
        print(part1 + "", part2 + "", name);
    }

    public static void print(long part1, String part2, String name) {
        print(part1 + "", part2, name);
    }

    public static void print(String part1, long part2, String name) {
        print(part1, part2 + "", name);
    }

    public static void print(String part1, String part2, String name) {
        System.out.println("--- " + name + " ---");
        System.out.println("Part 1:");
        System.out.println(part1);
        System.out.println();
        System.out.println("Part 2:");
        System.out.println(part2);
        System.out.println();
    }

    public static String read(boolean[][] display) {
        if (display.length == 6) {
            HashMap<Integer, Character> letters = new HashMap<>();
            letters.put(422148690, 'A');
            letters.put(959335004, 'B');
            letters.put(422068812, 'C');
            letters.put(1024344606, 'E');
            letters.put(1024344592, 'F');
            letters.put(422074958, 'G');
            letters.put(623856210, 'H');
            letters.put(474091662, 'I');
            letters.put(203491916, 'J');
            letters.put(625758866, 'K');
            letters.put(554189342, 'L');
            letters.put(422136396, 'O');
            letters.put(959017488, 'P');
            letters.put(959017618, 'R');
            letters.put(623462988, 'U');
            letters.put(588583044, 'Y');
            letters.put(1008869918, 'Z');
            String text = "";
            for (int i = 0; i < display[0].length; i += 5) {
                int hash = 0;
                for (int j = 0; j < 6; ++j) {
                    for (int k = 0; k < 5; ++k) {
                        hash <<= 1;
                        if (i + k < display[0].length && display[j][i + k]) {
                            ++hash;
                        }
                    }
                }
                if (letters.containsKey(hash)) {
                    text += letters.get(hash);
                } else {
                    text = "ERROR: New Letter (" + hash + ")\n";
                    for (boolean[] row : display) {
                        for (int j = i; j < i + 5 && j < row.length; ++j) {
                            text += row[j] ? '#' : ' ';
                        }
                        text += '\n';
                    }
                    break;
                }
            }
            return text;
        }
        HashMap<Long, Character> letters = new HashMap<>();
        letters.put(1126328852231362686L, 'B');
        letters.put(549863600932653150L, 'C');
        letters.put(1144057308981102624L, 'F');
        letters.put(549863601050360029L, 'G');
        letters.put(603911296530126945L, 'H');
        letters.put(126672675233474716L, 'J');
        letters.put(585610922974906431L, 'L');
        letters.put(608485791103334625L, 'N');
        letters.put(1126328852214319136L, 'P');
        letters.put(1126328852281960545L, 'R');
        letters.put(1135193120993052735L, 'Z');
        String text = "";
        for (int i = 0; i < display[0].length; i += 8) {
            long hash = 0;
            for (int j = 0; j < 10; ++j) {
                for (int k = 0; k < 6; ++k) {
                    hash <<= 1;
                    if (i + k < display[0].length && display[j][i + k]) {
                        ++hash;
                    }
                }
            }
            if (letters.containsKey(hash)) {
                text += letters.get(hash);
            } else {
                text = "ERROR: New Letter (" + hash + ")\n";
                for (boolean[] row : display) {
                    for (int j = i; j < i + 6 && j < row.length; ++j) {
                        text += row[j] ? '#' : ' ';
                    }
                    text += '\n';
                }
                break;
            }
        }
        return text;
    }

    // ==============================
    // Math Functions
    // ==============================
    public static long GCD(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (b == 0) {
            return a;
        }
        return GCD(b, a % b);
    }

    public static long LCM(long a, long b) {
        return (a / GCD(a, b)) * b;
    }

    public static BigInteger factorial(BigInteger num) {
        BigInteger product = BigInteger.ONE;
        while (num.compareTo(BigInteger.ONE) > 0) {
            product = product.multiply(num);
            num = num.subtract(BigInteger.ONE);
        }
        return product;
    }

    public static BigInteger[] crossProduct(BigInteger[] a, BigInteger[] b) {
        if (a.length == 2) {
            return crossProduct(Arrays.copyOf(a, 3), Arrays.copyOf(b, 3));
        }

        return new BigInteger[] {
                a[1].multiply(b[2]).subtract(a[2].multiply(b[1])),
                a[2].multiply(b[0]).subtract(a[0].multiply(b[2])),
                a[0].multiply(b[1]).subtract(a[1].multiply(b[0]))
        };
    }

    public static BigInteger dotProduct(BigInteger[] a, BigInteger[] b) {
        BigInteger sum = new BigInteger("0");
        for (int i = 0; i < a.length; ++i) {
            sum = sum.add(a[i].multiply(b[i]));
        }
        return sum;
    }

    // ==============================
    // Misc. Node/Map Functions
    // ==============================
    public static int BFS(HashMap<ArrayState, Character> map, int sourceX, int sourceY, int destX,
            int destY) {
        HashSet<ArrayState> history = new HashSet<>();
        Queue<ArrayState> queue = new LinkedList<>();
        queue.add(new ArrayState(new int[] { sourceX, sourceY }));
        int steps = 0;
        while (!queue.isEmpty()) {
            ++steps;
            Queue<ArrayState> newQueue = new LinkedList<>();
            while (!queue.isEmpty()) {
                ArrayState state = queue.remove();
                history.add(state);
                int x = state.getArray()[0];
                int y = state.getArray()[1];

                for (int j = 0; j < 4; ++j) {
                    int newX = x;
                    int newY = y;
                    switch (j) {
                        case 0 -> ++newY;
                        case 1 -> --newY;
                        case 2 -> ++newX;
                        case 3 -> --newX;
                    }

                    if (newX == destX && newY == destY) {
                        return steps;
                    }

                    ArrayState newState = new ArrayState(new int[] { newX, newY });
                    if (history.contains(newState) || queue.contains(newState)
                            || newQueue.contains(newState)) {
                        continue;
                    }
                    if (map.containsKey(newState) && map.get(newState) == '.') {
                        newQueue.add(newState);
                    }
                }
            }
            queue = newQueue;
        }
        return steps - 1;
    }

    public static int BFS(HashMap<ArrayState, Character> map, int sourceX, int sourceY) {
        return BFS(map, sourceX, sourceY, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    public static int[][] distMap(ArrayList<String> nodeNames, ArrayList<String[]> dists,
            boolean bidirectional) {
        int[][] table = new int[nodeNames.size()][nodeNames.size()];

        for (String[] dist : dists) {
            int first = nodeNames.indexOf(dist[0]);
            int other = nodeNames.indexOf(dist[1]);

            table[first][other] = Integer.parseInt(dist[2]);
            if (bidirectional) {
                table[other][first] = table[first][other];
            }
        }

        return table;
    }

    // ==============================
    // String Functions
    // ==============================
    public static String trim(String string, char c) {
        int start = 0;
        while (start < string.length() && string.charAt(start) == c) {
            ++start;
        }
        if (start == string.length()) {
            return "";
        }
        int end = string.length();
        while (string.charAt(end - 1) == c) {
            --end;
        }
        return string.substring(start, end);
    }

    public static String pad(String string, char c, int length, boolean left) {
        while (string.length() < length) {
            if (left) {
                string = c + string;
            } else {
                string += c;
            }
        }
        return string;
    }

    public static int[] intSplit(String string) {
        return intSplit(string, "\\D");
    }

    @Deprecated
    public static int[] intSplit(String string, String delim){
        return intSplit(string, delim, 10);
    }

    public static int[] intSplit(String string, int radix){
        return intSplit(string, "\\D", radix);
    }

    public static int[] intSplit(String string, String delim, int radix) {
        String[] split = string.split(delim);
        int[] intSplit = new int[split.length];

        for (int i = 0; i < split.length; ++i) {
            intSplit[i] = Integer.parseInt(split[i].trim(),radix);
        }

        return intSplit;
    }

    public static long[] longSplit(String string, String delim) {
        String[] split = string.split(delim);
        long[] longSplit = new long[split.length];

        for (int i = 0; i < split.length; ++i) {
            longSplit[i] = Long.parseLong(split[i].trim());
        }

        return longSplit;
    }

    // ==============================
    // Array Functions
    // ==============================
    public static int indexOf(char[] array, char value) {
        for (int i = 0; i < array.length; ++i) {
            if (array[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public static boolean contains(int[] array, int value) {
        for (int num : array) {
            if (num == value) {
                return true;
            }
        }
        return false;
    }

    public static String toString(char[][] matrix) {
        StringBuilder str = new StringBuilder();
        for (char[] row : matrix) {
            str.append(Arrays.toString(row));
        }
        return str.toString();
    }

    public static char[][] toCharMatrix(String str) {
        String[] split = str.split("\n");
        char[][] matrix = new char[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = split[i].toCharArray();
        }
        return matrix;
    }

    public static String concatenate(int[] array) {
        StringBuilder str = new StringBuilder();
        for (int num : array) {
            str.append(num);
        }
        return str.toString();
    }

    public static String concatenate(char[] array) {
        StringBuilder str = new StringBuilder();
        for (char c : array) {
            str.append(c);
        }
        return str.toString();
    }

    public static int concatenateInt(int[] array) {
        return concatenateInt(array, 10);
    }

    public static int concatenateInt(int[] array, int radix) {
        StringBuilder str = new StringBuilder();
        for (int num : array) {
            str.append(num);
        }
        return Integer.parseInt(str.toString(), radix);
    }

    public static long concatenateLong(int[] array) {
        StringBuilder str = new StringBuilder();
        for (int num : array) {
            str.append(num);
        }
        return Long.parseLong(str.toString());
    }

    public static int count(char[] array, char match) {
        int count = 0;
        for (char c : array) {
            if (c == match) {
                ++count;
            }
        }
        return count;
    }

    public static int count(boolean[] array) {
        int count = 0;
        for (boolean b : array) {
            if (b) {
                ++count;
            }
        }
        return count;
    }

    public static int maxIndex(int[] array) {
        int index = 0;
        for (int i = 1; i < array.length; ++i) {
            if (array[i] > array[index]) {
                index = i;
            }
        }
        return index;
    }

    public static int sum(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    public static int absSum(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += Math.abs(num);
        }
        return sum;
    }

    // ==============================
    // Hashing Functions
    // ==============================
    public static String md5(String string, boolean fill) {
        // Create the hasher
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (Exception e) {
            return "";
        }
        // Find the hash of the string
        md.update(string.getBytes(), 0, string.length());
        String hash = new BigInteger(1, md.digest()).toString(16);

        if (fill) {
            hash = pad(hash, '0', 32, true);
        }

        return hash;
    }

    public static String md5(String string) {
        return md5(string, false);
    }

    public static String knotHash(String input) {
        // The list of numbers
        int[] list = new int[256];
        for (int i = 1; i < list.length; ++i) {
            list[i] = i;
        }
        // The values to be carried over between twists
        int skip = 0;
        int position = 0;

        // Add the extra turns
        input += "\021\037I/\027";
        // Create the list of lengths based on the ascii characters
        int[] lengths = input.chars().toArray();
        // Perform the twists 64 times
        for (int i = 0; i < 64; ++i) {
            position = knotHashRotation(list, lengths, position, skip);
            skip += lengths.length;
        }

        // Create the hash
        String hash = "";
        // Loop through every dense value
        for (int i = 0; i < 16; ++i) {
            // Create the dense value by XORing each one
            int value = list[i * 16];
            for (int j = 1; j < 16; ++j) {
                value ^= list[i * 16 + j];
            }

            // Add the hex
            hash += pad(Integer.toHexString(value), '0', 2, true);
        }

        return hash;
    }

    public static int knotHashRotation(int[] list, int[] lengths, int position, int skip) {
        // Loop through every length
        for (int length : lengths) {
            // Skip small numbers
            if (length < 2) {
                position = (position + length + skip) % 256;
                ++skip;
                continue;
            }
            // Get the start and end positions of the reversed section
            int start = position;
            int end = position + length - 1;

            // Reverse the section
            for (int i = 0; i < (end - start + 1) / 2; ++i) {
                // Switch the two numbers
                int help = list[(start + i) % 256];
                list[(start + i) % 256] = list[(end - i) % 256];
                list[(end - i) % 256] = help;
            }

            // Change the current position
            position = (position + length + skip) % 256;
            // Increment the skip
            ++skip;
        }
        return position;
    }
}