package com.aoc.mylibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * A container for many useful functions for completing <a href="https://adventofcode.com/">Advent
 * Of Code</a> puzzles.
 */

public class Library {
    private static final Logger LOGGER = Logger.getLogger("Library");

    private Library() {
        /* This utility class should not be instantiated */
    }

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
        } catch (FileNotFoundException e) {
            LOGGER.log(Level.SEVERE, "File not found", e);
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
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "File not found", e);
            System.exit(1);
            return null;
        }
    }

    public static String[] getStringArray(String[] args) {
        return getStringArray(args, "\n");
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

    public static String[][][] getStringTensor(String[] args, String delim) {
        return getStringTensor(args, "\n", delim, " ");
    }

    public static String[][][] getStringTensor(String[] args, String delim1, String delim2,
            String delim3) {
        String[] split = getString(args).split(delim1);
        String[][][] tensor = new String[split.length][][];
        for (int i = 0; i < split.length; ++i) {
            String[] split2 = split[i].split(delim2);
            tensor[i] = new String[split2.length][];
            for (int j = 0; j < split2.length; ++j) {
                tensor[i][j] = split2[j].split(delim3);
            }
        }
        return tensor;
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
            for (int j = 0; j < chars[i].length; ++j) {
                matrix[i][j] = chars[i][j] - '0';
            }
        }
        return matrix;
    }

    public static int getInt(String[] args) {
        return Integer.parseInt(stripNonNumberLines(getString(args)));
    }

    public static int[] getIntArray(String[] args) {
        return getIntArray(args, 10);
    }

    public static int[] getIntArray(String[] args, int radix) {
        return intSplit(getString(args), radix);
    }

    public static int[][] getIntMatrix(String[] args) {
        return getIntMatrix(args, "\n");
    }

    public static int[][] getIntMatrix(String[] args, String delim) {
        String[] split = stripNonNumberLines(getString(args)).split(delim);
        int[][] matrix = new int[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = intSplit(split[i]);
        }
        return matrix;
    }

    public static long[] getLongArray(String[] args) {
        return longSplit(getString(args));
    }

    public static long[][] getLongMatrix(String[] args) {
        return getLongMatrix(args, "\n");
    }

    public static long[][] getLongMatrix(String[] args, String delim) {
        String[] split = stripNonNumberLines(getString(args)).split(delim);
        long[][] matrix = new long[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = longSplit(split[i]);
        }
        return matrix;
    }

    public static char[] getCharArray(String[] args) {
        return getString(args).toCharArray();
    }

    public static char[][] getCharMatrix(String[] args) {
        String[] split = getString(args, false).split("\n");
        char[][] grid = new char[split.length][];
        for (int i = 0; i < split.length; ++i) {
            grid[i] = split[i].toCharArray();
        }
        return grid;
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

    public static boolean[] getBooleanArray(String[] args, char match) {
        char[] input = getCharArray(args);
        boolean[] array = new boolean[input.length];
        for (int i = 0; i < input.length; ++i) {
            array[i] = input[i] == match;
        }
        return array;
    }

    public static Set<ArrayState> getArrayStateSet(String[] args) {
        return getArrayStateSet(args, '#');
    }

    public static Set<ArrayState> getArrayStateSet(String[] args, char on) {
        Set<ArrayState> states = new HashSet<>();
        char[][] grid = getCharMatrix(args);
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                if (grid[i][j] == on) {
                    states.add(new ArrayState(j, i));
                }
            }
        }
        return states;
    }

    public static List<ArrayState> getArrayStateList(String[] args) {
        return getArrayStateList(args, '#');
    }

    public static List<ArrayState> getArrayStateList(String[] args, char on) {
        List<ArrayState> states = new ArrayList<>();
        char[][] grid = getCharMatrix(args);
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                if (grid[i][j] == on) {
                    states.add(new ArrayState(j, i));
                }
            }
        }
        return states;
    }

    public static IntCode getIntCode(String[] args) {
        return new IntCode(getString(args));
    }

    public static Assembunny getAssembunny(String[] args) {
        return new Assembunny(getStringMatrix(args));
    }

    public static JsonObject getJsonObject(String[] args) {
        return new JsonObject(getString(args));
    }

    public static RangeSolver getRangeSolver(String[] args) {
        return new RangeSolver(getLongMatrix(args));
    }

    // ==============================
    // Printing Answers
    // ==============================
    public static void print(long part1, long part2, String name) {
        print(String.valueOf(part1), String.valueOf(part2) + "", name);
    }

    public static void print(long part1, StringBuilder part2, String name) {
        print(part1, part2.toString(), name);
    }

    public static void print(long part1, String part2, String name) {
        print(String.valueOf(part1), part2, name);
    }

    public static void print(StringBuilder part1, long part2, String name) {
        print(part1.toString(), part2, name);
    }

    public static void print(String part1, long part2, String name) {
        print(part1, String.valueOf(part2), name);
    }

    public static void print(StringBuilder part1, StringBuilder part2, String name) {
        print(part1.toString(), part2.toString(), name);
    }

    public static void print(StringBuilder part1, String part2, String name) {
        print(part1.toString(), part2, name);
    }

    @SuppressWarnings("java:S106")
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
        HashMap<Long, Character> letters = new HashMap<>();
        StringBuilder text = new StringBuilder();
        if (display.length == 6) {
            letters.put(422148690L, 'A');
            letters.put(959335004L, 'B');
            letters.put(422068812L, 'C');
            letters.put(1024344606L, 'E');
            letters.put(1024344592L, 'F');
            letters.put(422074958L, 'G');
            letters.put(623856210L, 'H');
            letters.put(474091662L, 'I');
            letters.put(203491916L, 'J');
            letters.put(625758866L, 'K');
            letters.put(554189342L, 'L');
            letters.put(422136396L, 'O');
            letters.put(959017488L, 'P');
            letters.put(959017618L, 'R');
            letters.put(623462988L, 'U');
            letters.put(588583044L, 'Y');
            letters.put(1008869918L, 'Z');
            for (int i = 0; i < display[0].length; i += 5) {
                long hash = 0;
                for (int j = 0; j < 6; ++j) {
                    for (int k = 0; k < 5; ++k) {
                        hash <<= 1;
                        if (i + k < display[0].length && display[j][i + k]) {
                            ++hash;
                        }
                    }
                }
                if (letters.containsKey(hash)) {
                    text.append(letters.get(hash));
                } else {
                    text.replace(0, text.length(), "ERROR: New Letter (" + hash + ")\n");
                    for (boolean[] row : display) {
                        for (int j = i; j < i + 5 && j < row.length; ++j) {
                            text.append(row[j] ? '#' : ' ');
                        }
                        text.append('\n');
                    }
                    break;
                }
            }
            return text.toString();
        } else {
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
                    text.append(letters.get(hash));
                } else {
                    text.replace(0, text.length(), "ERROR: New Letter (" + hash + ")\n");
                    for (boolean[] row : display) {
                        for (int j = i; j < i + 6 && j < row.length; ++j) {
                            text.append(row[j] ? '#' : ' ');
                        }
                        text.append('\n');
                    }
                    break;
                }
            }
        }
        return text.toString();
    }

    // ==============================
    // Math Functions
    // ==============================
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    public static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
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
        BigInteger sum = BigInteger.valueOf(0L);
        for (int i = 0; i < a.length; ++i) {
            sum = sum.add(a[i].multiply(b[i]));
        }
        return sum;
    }

    // ==============================
    // Misc. Node/Map Functions
    // ==============================
    public static void fillDeadEnds(char[][] map) {
        Set<ArrayState> queue = new HashSet<>();
        for (int i = 1; i < map.length - 1; ++i) {
            for (int j = 1; j < map[0].length - 1; ++j) {
                if (map[i][j] == '.') {
                    queue.add(new ArrayState(j, i));
                }
            }
        }

        while (!queue.isEmpty()) {
            queue.removeIf(s -> s.getAdjacent().stream()
                    .filter(n -> map[n.getArray()[1]][n.getArray()[0]] == '#').count() < 3);
            queue.forEach(s -> map[s.getArray()[1]][s.getArray()[0]] = '#');
            queue = queue.stream().map(s -> s.getAdjacent()).flatMap(Set::stream)
                    .filter(s -> map[s.getArray()[1]][s.getArray()[0]] == '.')
                    .collect(Collectors.toSet());
        }
    }

    public static int getLocationCount(Map<ArrayState, Character> map,
            ArrayState initialState) {
        return getLocationCount(map, initialState, Integer.MAX_VALUE);
    }

    public static int getLocationCount(Map<ArrayState, Character> map, ArrayState initialState,
            int maxSteps) {
        Set<ArrayState> queue = new HashSet<>();
        HashSet<ArrayState> history = new HashSet<>();

        queue.add(initialState);
        history.add(initialState);

        for (int steps = 0; !queue.isEmpty() && steps < maxSteps; ++steps) {
            queue = queue.stream().map(s -> s.getAdjacent())
                    .flatMap(Set::stream)
                    .filter(state -> !history.contains(state)
                            && map.getOrDefault(state, '#') != '#')
                    .collect(Collectors.toSet());

            history.addAll(queue);
        }
        return history.size();
    }

    public static int getSteps(Map<ArrayState, Character> map, ArrayState initialState) {
        return getSteps(map, initialState, '#');
    }

    public static int getSteps(Map<ArrayState, Character> map, ArrayState initialState,
            char target) {
        Set<ArrayState> queue = new HashSet<>();
        HashSet<ArrayState> history = new HashSet<>();

        queue.add(initialState);
        history.add(initialState);

        int steps;
        for (steps = 0; queue.stream().noneMatch(s -> map.get(s) == target); ++steps) {
            queue = queue.stream().map(s -> s.getAdjacent())
                    .flatMap(Set::stream)
                    .filter(state -> !history.contains(state)
                            && map.getOrDefault(state, '#') != '#')
                    .collect(Collectors.toSet());

            if (queue.isEmpty()) {
                return steps;
            }

            history.addAll(queue);
        }
        return steps;
    }

    public static int[][] distMap(List<String> nodeNames, String[][] dists,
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

    public static long aStar(AStarNode... initial) {
        PriorityQueue<AStarNode> queue = new PriorityQueue<>();
        queue.addAll(Arrays.asList(initial));
        return aStar(queue);
    }

    /**
     * Perform A* using the given queue. If a non-PriorityQueue is provided, results may vary, as
     * this method returns the steps of the first finished node to come off the queue.
     * 
     * @param queue the queue to iterate over for next states
     * @return the distance of the first finished node to come off the queue
     */
    public static long aStar(Queue<AStarNode> queue) {
        HashMap<AStarNode, Long> history = new HashMap<>();

        for (AStarNode node : queue) {
            history.put(node, node.g());
        }

        while (!queue.isEmpty()) {
            AStarNode state = queue.remove();
            if (history.get(state) < state.g()) {
                continue;
            }
            if (state.isComplete()) {
                return state.g();
            }
            Set<AStarNode> neighbors = new HashSet<>(state.neighbors());
            neighbors.removeIf(
                    neighbor -> neighbor.g() >= history.getOrDefault(neighbor, Long.MAX_VALUE));
            neighbors.forEach(neighbor -> history.put(neighbor, neighbor.g()));
            queue.addAll(neighbors);
        }

        return -1;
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

    public static String pad(String s, char c, int length, boolean left) {
        StringBuilder string = new StringBuilder(s);
        while (string.length() < length) {
            if (left) {
                string.insert(0, c);
            } else {
                string.append(c);
            }
        }
        return string.toString();
    }

    private static String stripNonNumberLines(String string) {
        int first = -1;
        int last = -1;

        for (int i = 0; i < string.length(); i++) {
            if (Character.isDigit(string.charAt(i))) {
                if (first == -1)
                    first = i;
                last = i;
            }
        }

        if (first == -1)
            return "";

        int start = string.lastIndexOf('\n', first);
        int end = string.indexOf('\n', last);

        return string.substring(start == -1 ? 0 : start + 1,
                end == -1 ? string.length() : end);
    }

    public static int[] intSplit(String string) {
        return intSplit(string, 10);
    }

    public static int[] intSplit(String string, int radix) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Matcher matcher = Pattern.compile("(?:(?<![\\p{L}\\d])-)?\\d+").matcher(string);
        while (matcher.find()) {
            numbers.add(Integer.parseInt(matcher.group(), radix));
        }

        int[] array = new int[numbers.size()];
        for (int i = 0; i < array.length; ++i) {
            array[i] = numbers.get(i);
        }

        return array;
    }

    public static long[] longSplit(String string) {
        ArrayList<Long> numbers = new ArrayList<>();
        Matcher matcher = Pattern.compile("(?<![\\p{L}\\d])-?\\d+").matcher(string);
        while (matcher.find()) {
            numbers.add(Long.parseLong(matcher.group()));
        }

        long[] array = new long[numbers.size()];
        for (int i = 0; i < array.length; ++i) {
            array[i] = numbers.get(i);
        }

        return array;
    }

    public static String[][] toStringMatrix(String string) {
        return toStringMatrix(string, " ");
    }

    public static String[][] toStringMatrix(String string, String delim) {
        return toStringMatrix(string, "\n", delim);
    }

    public static String[][] toStringMatrix(String string, String delim1, String delim2) {
        String[] split = string.split(delim1);
        String[][] matrix = new String[split.length][];
        for (int i = 0; i < split.length; ++i) {
            matrix[i] = split[i].split(delim2);
        }
        return matrix;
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

    public static int count(String string, char match) {
        int count = 0;
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) == match) {
                ++count;
            }
        }
        return count;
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

    public static int count(char[][] matrix, char match) {
        int count = 0;
        for (char[] row : matrix) {
            count += count(row, match);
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

    public static int count(boolean[][] matrix) {
        int count = 0;
        for (boolean[] row : matrix) {
            count += count(row);
        }
        return count;
    }

    public static int min(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; ++i) {
            min = Math.min(min, array[i]);
        }
        return min;
    }

    public static long min(long[] array) {
        long min = array[0];
        for (int i = 1; i < array.length; ++i) {
            min = Math.min(min, array[i]);
        }
        return min;
    }

    public static int max(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; ++i) {
            max = Math.max(max, array[i]);
        }
        return max;
    }

    public static long max(long[] array) {
        long max = array[0];
        for (int i = 1; i < array.length; ++i) {
            max = Math.max(max, array[i]);
        }
        return max;
    }

    public static int max(int[][] matrix) {
        int max = matrix[0][0];
        for (int[] array : matrix) {
            max = Math.max(max, max(array));
        }
        return max;
    }

    public static int minIndex(int[] array) {
        int index = 0;
        for (int i = 1; i < array.length; ++i) {
            if (array[i] < array[index]) {
                index = i;
            }
        }
        return index;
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

    public static long sum(long[] array) {
        long sum = 0;
        for (long num : array) {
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
    public static String md5(String string) {
        return md5(string, false);
    }

    public static String md5(String string, boolean fill) {
        // Create the hasher
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException _) {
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
        StringBuilder hash = new StringBuilder();
        // Loop through every dense value
        for (int i = 0; i < 16; ++i) {
            // Create the dense value by XORing each one
            int value = list[i * 16];
            for (int j = 1; j < 16; ++j) {
                value ^= list[i * 16 + j];
            }

            // Add the hex
            hash.append(pad(Integer.toHexString(value), '0', 2, true));
        }

        return hash.toString();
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