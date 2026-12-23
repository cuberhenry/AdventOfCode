import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.SubsetList;

public class Main {
    private static final String NAME = "Day 25: Cryostasis";

    public static void main(String[] args) {
        // Create the program
        IntCode program = Library.getIntCode(args);

        // The answer to the problem
        String part1 = "";
        // Part 2 doesn't require code
        String part2 = "Trigger the Underflow";

        // The list of items not to pick up
        HashSet<String> forbiddenItems = new HashSet<>();
        forbiddenItems.add("escape pod");
        forbiddenItems.add("giant electromagnet");
        forbiddenItems.add("infinite loop");
        forbiddenItems.add("molten lava");
        forbiddenItems.add("photons");

        // The moves that get you to the sensor room
        String movesToDest = "";
        // The door that moves you to the pressure sensor room
        String nextDoor = "";
        // All of the moves from start that it takes to get to the current position
        Stack<String> moves = new Stack<>();
        // A list of states of moves
        HashSet<String> explored = new HashSet<>();
        // The starting position has been explored
        explored.add("[]");

        // All of the items held by the robot
        SubsetList<String> heldItems = new SubsetList<>();

        // Continue until all rooms have been searched
        while (true) {
            // Get output from the program
            StringBuilder outString = new StringBuilder();
            for (Long out : program.run()) {
                outString.append((char) out.longValue());
            }

            // Parse the output
            Scanner stringSc = new Scanner(outString.toString());
            String line = stringSc.nextLine();
            // Find the name of the current room
            while (!line.matches("== .* ==")) {
                line = stringSc.nextLine();
            }
            String roomName = line.substring(3, line.length() - 3);
            // Find the start of the list of doors
            while (!line.equals("Doors here lead:")) {
                line = stringSc.nextLine();
            }
            line = stringSc.nextLine();
            // The list of doors in this room
            ArrayList<String> doors = new ArrayList<>();
            while (!line.equals("")) {
                doors.add(line.substring(2));
                line = stringSc.nextLine();
            }
            line = stringSc.nextLine();
            ArrayList<String> items = new ArrayList<>();
            // Check if there are any items here
            if (line.equals("Items here:")) {
                line = stringSc.nextLine();
                // Get the names of the items
                while (!line.equals("")) {
                    items.add(line.substring(2));
                    line = stringSc.nextLine();
                }
            }
            stringSc.close();

            // Loop through each item
            for (String item : items) {
                // If it won't break the program
                if (!forbiddenItems.contains(item)) {
                    // Take it
                    program.addInput("take " + item);
                    heldItems.add(item);
                }
            }

            // The next direction to move in
            String direction = "";
            // Whether a new room is being entered
            boolean exploring = true;
            // A string representing the current moves
            String movesSoFar = moves.toString();
            // Choose the move
            if (roomName.equals("Security Checkpoint")) {
                // Save the door to the pressure sensor
                nextDoor = doors.get(1 - doors.indexOf(switch (moves.peek()) {
                    case "north" -> "south";
                    case "south" -> "north";
                    case "east" -> "west";
                    default -> "east";
                }));
                // Save the steps to return to this room
                movesToDest = moves.toString();
                // Not exploring a new room
                exploring = false;
                // Check each direction if there's a door, you haven't just come from that
                // direction, and you haven't been to that room
            } else if (doors.contains("north") && (moves.isEmpty() || !moves.peek().equals("south"))
                    && !explored.contains(movesSoFar.substring(0, movesSoFar.length() - 1)
                            + (movesSoFar.length() > 2 ? ", " : "") + "north]")) {
                direction = "north";
            } else if (doors.contains("south") && (moves.isEmpty() || !moves.peek().equals("north"))
                    && !explored.contains(movesSoFar.substring(0, movesSoFar.length() - 1)
                            + (movesSoFar.length() > 2 ? ", " : "") + "south]")) {
                direction = "south";
            } else if (doors.contains("east") && (moves.isEmpty() || !moves.peek().equals("west"))
                    && !explored.contains(movesSoFar.substring(0, movesSoFar.length() - 1)
                            + (movesSoFar.length() > 2 ? ", " : "") + "east]")) {
                direction = "east";
            } else if (doors.contains("west") && (moves.isEmpty() || !moves.peek().equals("east"))
                    && !explored.contains(movesSoFar.substring(0, movesSoFar.length() - 1)
                            + (movesSoFar.length() > 2 ? ", " : "") + "west]")) {
                direction = "west";
            } else if (moves.isEmpty()) {
                // All rooms have been explored
                // Return to the security checkpoint
                for (String dir : movesToDest.substring(1, movesToDest.length() - 1).split(", ")) {
                    program.addInput(dir);
                }
                program.run();
                break;
            } else {
                // Go back one room
                exploring = false;
            }

            if (exploring) {
                // Save relevant values for the new move
                moves.add(direction);
                explored.add(moves.toString());
            } else {
                // Go back one room
                direction = switch (moves.pop()) {
                    case "north" -> "south";
                    case "south" -> "north";
                    case "east" -> "west";
                    default -> "east";
                };
            }

            // Move in the indicated direction
            program.addInput(direction);
        }

        // Loop through each combination of items
        for (List<String> subset : heldItems) {
            // Drop all items that aren't in this combination
            for (String item : subset) {
                program.addInput("drop " + item);
            }
            // Move to the sensor
            program.addInput(nextDoor);

            // Get the program's output
            StringBuilder outString = new StringBuilder();
            for (Long out : program.run()) {
                outString.append((char) out.longValue());
            }

            // If you found the exit
            if (program.isFinished()) {
                // Parse the output
                Scanner stringSc = new Scanner(outString.toString());
                // Find the line that includes the answer
                String line = stringSc.nextLine();
                while (!line.matches(
                        "\"Oh, hello! You should be able to get in by typing \\d* on the keypad at the main airlock.\"")) {
                    line = stringSc.nextLine();
                }
                stringSc.close();

                // Print the answer
                part1 = line.split(" ")[11];
                break;
            }

            // Pick up all dropped items
            for (String item : subset) {
                program.addInput("take " + item);
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}