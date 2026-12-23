import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 20: Jurassic Jigsaw";

    // A tile of water
    private static class Tile {
        // The actual water of the tile
        private ArrayList<String> water = new ArrayList<>();
        // The tile's ID
        private final int tileID;
        // The edge encodings [top, right, bottom, left]
        private final int[] edges = new int[4];
        // The width of the tile
        private int width;

        // Scanner constructor
        public Tile(String[] input) {
            // Save the tile ID
            tileID = Integer.parseInt(input[0].substring(5, input[0].indexOf(':')));
            // Continue until the tile ends
            for (int i = 1; i < input.length; ++i) {
                // Add the next line
                water.add(input[i]);
            }
            // Create a number representing the edges clockwise
            for (int i = 0; i < water.size(); ++i) {
                // Multiply by two
                edges[0] <<= 1;
                edges[1] <<= 1;
                edges[2] <<= 1;
                edges[3] <<= 1;
                // Save the next bit
                // Top left to right
                edges[0] += water.get(0).charAt(i) == '#' ? 1 : 0;
                // Right top to bottom
                edges[1] += water.get(i).charAt(water.size() - 1) == '#' ? 1 : 0;
                // Bottom right to left
                edges[2] += water.get(water.size() - 1).charAt(water.size() - 1 - i) == '#' ? 1 : 0;
                // Left bottom to top
                edges[3] += water.get(water.size() - 1 - i).charAt(0) == '#' ? 1 : 0;
            }

            // Save the width of the tile
            width = water.size();

            // Remove the border
            water.removeFirst();
            water.removeLast();
            water.replaceAll(t -> t.substring(1, t.length() - 1));
        }

        // Getter for tileID
        public int getID() {
            return tileID;
        }

        // Getter for tile
        public List<String> getWater() {
            return water;
        }

        // Finds the tile that goes in the direction of the current tile
        public Tile get(int dir, List<Tile> tiles) {
            // Look for each tile
            for (Tile t : tiles) {
                // If it has an edge that matches this
                if (t.hasEdge((2 + dir) % 4, edges[dir])) {
                    // Return it
                    return t;
                }
            }
            // No matching edges, it's an edge or corner
            return null;
        }

        // If it has an edge, orients the piece to line up correctly
        public boolean hasEdge(int dir, int match) {
            // Get the reverse of the edge
            int opposite = invert(match);
            // Whether it has an edge that matches either forwards or backwards
            boolean hasOpposite = false;
            boolean hasMatch = false;
            // Look at each edge
            for (int i = 0; i < 4 && !hasMatch; ++i) {
                // Save if it matches either one
                if (edges[i] == opposite) {
                    hasOpposite = true;
                    break;
                }
                if (edges[i] == match) {
                    hasMatch = true;
                }
            }

            // If the edges both match clockwise, this tile needs to be flipped
            if (hasMatch) {
                flip();
            }

            // If it matches
            if (hasMatch || hasOpposite) {
                // Rotate until the pieces are lined up
                while (edges[dir] != opposite) {
                    rotate();
                }
                // They do match
                return true;
            }

            // No edge here
            return false;
        }

        // Flip the tile top to bottom
        public void flip() {
            // Reverse the rows
            Collections.reverse(water);
            // Invert the left and right edges
            edges[1] = invert(edges[1]);
            edges[3] = invert(edges[3]);
            // Invert and swap the top and bottom edges
            int helper = invert(edges[0]);
            edges[0] = invert(edges[2]);
            edges[2] = helper;
        }

        // Rotate the tile clockwise
        public void rotate() {
            // Create the new tile
            ArrayList<String> rotated = new ArrayList<>();
            // Loop left to right
            for (int i = 0; i < water.size(); ++i) {
                StringBuilder row = new StringBuilder();
                // Loop bottom to top
                for (int j = water.size() - 1; j >= 0; --j) {
                    row.append(water.get(j).charAt(i));
                }
                rotated.add(row.toString());
            }
            water = rotated;

            // Rotate the edges clockwise
            int helper = edges[0];
            edges[0] = edges[3];
            edges[3] = edges[2];
            edges[2] = edges[1];
            edges[1] = helper;
        }

        // Invert the number using the number of digits of each edge
        public int invert(int num) {
            int inverted = 0;
            // Loop through each digit
            for (int i = 0; i < width; ++i) {
                // Move digits over
                inverted <<= 1;
                // Add the new digit
                if ((num & 1 << i) != 0) {
                    ++inverted;
                }
            }
            return inverted;
        }

        // Merge this tile to another tile to the right of it
        public void mergeHorizontal(Tile other) {
            List<String> otherTile = other.getWater();
            // Add each row
            for (int i = 0; i < otherTile.size(); ++i) {
                water.set(i, water.get(i) + otherTile.get(i));
            }
            // Save the new width
            width = water.getFirst().length();
        }

        // Merge this tile to another tile below it
        public void mergeVertical(Tile other) {
            // Add all the rows at the bottom
            water.addAll(other.getWater());
        }

        // Count the roughness of the water if there are monsters
        public int count() {
            // The number of #
            int count = 0;
            // The number of monsters
            int monsters = 0;

            // Loop through each square
            for (int i = 0; i < width; ++i) {
                for (int j = 0; j < width; ++j) {
                    if (water.get(i).charAt(j) == '#') {
                        ++count;
                        // If there's room for a monster
                        if (i > 0 && i < water.size() - 1 && j < water.size() - 19) {
                            // The 14 other squares that have to be #
                            int[][] monster = { { 1, 1 }, { 4, 1 }, { 5, 0 }, { 6, 0 },
                                    { 7, 1 }, { 10, 1 }, { 11, 0 }, { 12, 0 },
                                    { 13, 1 }, { 16, 1 }, { 17, 0 },
                                    { 18, 0 }, { 19, 0 }, { 18, -1 } };

                            boolean isMonster = true;
                            // Loop through each square
                            for (int[] offset : monster) {
                                // If it's not a #, it's not a monster
                                if (water.get(i + offset[1]).charAt(j + offset[0]) == '.') {
                                    isMonster = false;
                                    break;
                                }
                            }
                            // If it's a monster, add it
                            if (isMonster) {
                                ++monsters;
                            }
                        }
                    }
                }
            }

            // If there are monsters
            if (monsters > 0) {
                // Return the #s that aren't a part of a monster
                return count - 15 * monsters;
            }
            // Return 0
            return 0;
        }
    }

    public static void main(String[] args) {
        String[][] input = Library.getStringMatrix(args, "\n\n", "\n");
        // The list of all unplaced tiles
        ArrayList<Tile> tiles = new ArrayList<>();
        for (String[] tile : input) {
            // Take in all the tiles
            tiles.add(new Tile(tile));
        }

        // Start at the first tile
        ArrayList<Tile> row = new ArrayList<>();
        row.add(tiles.removeFirst());

        // Search to the left
        Tile left = row.getFirst().get(3, tiles);
        // As long as there's a tile to the left
        while (left != null) {
            // Remove it from tiles
            tiles.remove(left);
            // Add it to the left
            row.add(0, left);
            left = left.get(3, tiles);
        }

        // Search to the right
        Tile right = row.getLast().get(1, tiles);
        // As long as there's a tile to the right
        while (right != null) {
            // Remove it from tiles
            tiles.remove(right);
            // Add it to the right
            row.add(right);
            right = right.get(1, tiles);
        }

        // The two dimensional grid of tiles
        ArrayList<ArrayList<Tile>> grid = new ArrayList<>();
        grid.add(row);

        // Search above
        Tile top = row.getFirst().get(0, tiles);
        // As long as there's a tile above
        while (top != null) {
            // Remove it from tiles
            tiles.remove(top);
            // Create a new row
            ArrayList<Tile> newRow = new ArrayList<>();
            newRow.add(top);
            // Add the tile above each tile in the current top row
            for (int i = 1; i < row.size(); ++i) {
                newRow.add(row.get(i).get(0, tiles));
                tiles.remove(newRow.get(i));
            }
            row = newRow;
            // Add the row above
            grid.add(0, row);
            top = row.getFirst().get(0, tiles);
        }

        row = grid.getLast();
        // Search below
        Tile bottom = row.getFirst().get(2, tiles);
        // As long as there's a tile below
        while (bottom != null) {
            // Remove it from tiles
            tiles.remove(bottom);
            // Create a new row
            ArrayList<Tile> newRow = new ArrayList<>();
            newRow.add(bottom);
            // Add the tile below each tile in the current bottom row
            for (int i = 1; i < row.size(); ++i) {
                newRow.add(row.get(i).get(2, tiles));
                tiles.remove(newRow.get(i));
            }
            row = newRow;
            // Add the row below
            grid.add(row);
            bottom = row.getFirst().get(2, tiles);
        }

        // Part 1 finds the product of the corners' tile IDs
        // Find the product
        long part1 = grid.getFirst().getFirst().getID();
        part1 *= grid.getLast().getFirst().getID();
        part1 *= grid.getFirst().getLast().getID();
        part1 *= grid.getLast().getLast().getID();

        // Part 2 finds the roughness of the water
        int part2 = 0;
        // Merge all of the tiles into one
        Tile image = null;
        for (ArrayList<Tile> line : grid) {
            // Merge each row
            Tile width = line.getFirst();
            for (int i = 1; i < line.size(); ++i) {
                width.mergeHorizontal(line.get(i));
            }
            // Merge the rows together
            if (image == null) {
                image = width;
            } else {
                image.mergeVertical(width);
            }
        }

        // Loop through each orientation
        for (int i = 0; i < 8; ++i) {
            // Flip every fourth, rotate the rest
            if (i % 4 == 3) {
                image.flip();
            } else {
                image.rotate();
            }
            // Count sea monsters
            part2 = image.count();
            // More than 0 means it's the answer
            if (part2 > 0) {
                break;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}