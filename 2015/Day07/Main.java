import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: Some Assembly Required";

    public static void main(String[] args) {
        Scanner sc = Library.getScanner(args);
        // The current values of all wires
        HashMap<String, Integer> hashmap = new HashMap<>();
        // The list of wires still needing calculation
        ArrayList<String[]> gates = new ArrayList<>();

        // Take in all input
        while (sc.hasNext()) {
            gates.add(sc.nextLine().split(" "));
        }

        // Resolve the gates
        resolve(hashmap, gates);

        // Find the value of wire a
        int part1 = hashmap.get("a");

        // Restart with b as a
        hashmap.clear();
        hashmap.put("b", part1);
        resolve(hashmap, gates);

        // Find the new value of wire a
        int part2 = hashmap.get("a");

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Finds the resulting values of all wires and sorts gates into a solvable order.
     * 
     * @param hashmap a map of the value of every wire
     * @param gates   a list of all gates
     */
    private static void resolve(HashMap<String, Integer> hashmap, ArrayList<String[]> gates) {
        // Loop through every line
        for (int i = 0; i < gates.size();) {
            // Get the gate
            String[] gate = gates.get(i);
            if (hashmap.containsKey(gate[gate.length - 1])) {
                ++i;
                continue;
            }
            // Direct assignment
            if (gate.length == 3) {
                // The value of the wire
                Integer num = getValue(hashmap, gate[0]);
                if (num == null) {
                    // Unknown value, delay calculation
                    gates.add(gates.remove(i));
                    continue;
                }
                // Add the value to the hashmap
                hashmap.put(gate[2], num);
                // NOT gate
            } else if (gate.length == 4) {
                // The value of the wire
                Integer num = getValue(hashmap, gate[1]);
                if (num == null) {
                    // Unknown value, delay calculation
                    gates.add(gates.remove(i));
                    continue;
                }
                // Add the new value to the hashmap
                hashmap.put(gate[3], ~num);
            } else {
                // The value of the first wire
                Integer one = getValue(hashmap, gate[0]);
                // The value of the second wire
                Integer two = getValue(hashmap, gate[2]);
                if (one == null || two == null) {
                    // Unknown value, delay calculation
                    gates.add(gates.remove(i));
                    continue;
                }
                // Check the gate type
                hashmap.put(gate[4], switch (gate[1]) {
                    case "AND" -> one & two;
                    case "OR" -> one | two;
                    case "LSHIFT" -> one << two;
                    default -> (one & 65535) >>> two;
                });
            }
            // Value found, proceed to the next input
            ++i;
        }
    }

    /**
     * Gets a value for a gate input, or {@code null} if it hasn't been determined yet.
     * 
     * @param hashmap a map of the value of every wire
     * @param value   the wire or number value of the input
     * @return the value for the gate input, or {@code null} if it hasn't been determined yet
     */
    private static Integer getValue(HashMap<String, Integer> hashmap, String value) {
        // Check where to get the value from
        if (Character.isDigit(value.charAt(0))) {
            // Number
            return Integer.parseInt(value);
        } else if (hashmap.containsKey(value)) {
            // Wire
            return hashmap.get(value);
        }
        // Unknown value, delay calculation
        return null;
    }
}