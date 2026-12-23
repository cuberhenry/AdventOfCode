import java.util.ArrayList;
import java.util.HashMap;

import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 13: Mine Cart Madness";

    public static void main(String[] args) {
        // The tracks
        char[][] grid = Library.getCharMatrix(args);
        // The carts
        ArrayList<Pose> carts = new ArrayList<>();

        // Take in the map of inputs
        for (int i = 0; i < grid.length; ++i) {
            // Loop through every character
            for (int j = 0; j < grid[0].length; ++j) {
                // When a cart is found, add it to carts and replace it with the track that's under
                // it
                switch (grid[i][j]) {
                    case '^' -> {
                        carts.add(new Pose(j, i, Pose.Direction.NORTH));
                        grid[i][j] = '|';
                    }
                    case '>' -> {
                        carts.add(new Pose(j, i, Pose.Direction.EAST));
                        grid[i][j] = '-';
                    }
                    case 'v' -> {
                        carts.add(new Pose(j, i, Pose.Direction.SOUTH));
                        grid[i][j] = '|';
                    }
                    case '<' -> {
                        carts.add(new Pose(j, i, Pose.Direction.WEST));
                        grid[i][j] = '-';
                    }

                }
            }
        }

        // A map that says which direction the cart turns at an intersection
        HashMap<Pose, Character> intersectionDecider = new HashMap<>();
        carts.forEach(cart -> intersectionDecider.put(cart, 'L'));

        // The first collision
        String part1 = "";

        // Continue until there's only one cart
        while (carts.size() > 1) {
            // Move every cart
            for (int i = 0; i < carts.size(); ++i) {
                Pose cart = carts.get(i);
                cart.move();

                // Check for a crash
                int crashed = -1;
                // Loop through every cart
                for (int j = 0; j < carts.size(); ++j) {
                    Pose other = carts.get(j);
                    // If the carts have the same position and they're not the same
                    if (cart.getPosition().equals(other.getPosition()) && i != j) {
                        // Part 1 finds the location of the first crash
                        if (part1.isBlank()) {
                            part1 = cart.x() + "," + cart.y();
                        }

                        // Indicate which cart has been crashed into
                        crashed = j;
                        break;
                    }
                }

                // If there was a crash
                if (crashed != -1) {
                    // Remove both carts, adjusting the current iterator
                    carts.remove(crashed);
                    if (crashed < i) {
                        --i;
                    }
                    carts.remove(i);
                    --i;
                    // Skip to the next cart
                    continue;
                }

                // Determine next direction
                switch (grid[cart.y()][cart.x()]) {
                    // Determine next direction based on intersection decider
                    case '+' -> {
                        char direction = intersectionDecider.get(cart);
                        cart.turn(direction);
                        intersectionDecider.put(cart, switch (direction) {
                            case 'L' -> 'S';
                            case 'S' -> 'R';
                            default -> 'L';
                        });
                    }
                    // Rotate
                    case '/' -> {
                        switch (cart.dir()) {
                            case NORTH, SOUTH -> cart.turnRight();
                            default -> cart.turnLeft();
                        }
                    }
                    case '\\' -> {
                        switch (cart.dir()) {
                            case NORTH, SOUTH -> cart.turnLeft();
                            default -> cart.turnRight();
                        }
                    }
                }
            }

            // Reorder the carts from top left to bottom right
            carts.sort(Pose.readingOrder);
        }

        // The last cart after the collision
        String part2 = carts.getFirst().x() + "," + carts.getFirst().y();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}