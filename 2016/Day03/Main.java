import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 3: Squares With Three Sides";

    public static void main(String[] args) {
        // Take in all the triangle sides
        int[][] sides = Library.getIntMatrix(args);

        // The number of valid triangles
        int part1 = 0;
        int part2 = 0;

        // Loop through every three triangles
        for (int i = 0; i < sides.length; ++i) {
            // Horizontally
            if (validTriangle(sides[i][0], sides[i][1], sides[i][2])) {
                ++part1;
            }

            // Vertically
            if (i % 3 == 0) {
                for (int j = 0; j < 3; ++j) {
                    if (validTriangle(sides[i][j], sides[i + 1][j], sides[i + 2][j])) {
                        ++part2;
                    }
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Calculates whether a triangle can exist with the given side lengths.
     * 
     * @param a the first side of the triangle
     * @param b the second side of the triangle
     * @param c the third side of the triangle
     * @return whether a triangle can exist with the given side lengths
     */
    private static boolean validTriangle(int a, int b, int c) {
        // The perimeter of the triangle
        int perimeter = a + b + c;
        // The length of the longest side
        int longest = Math.max(a, Math.max(b, c));

        // Return whether the triangle is valid
        return longest < perimeter - longest;
    }
}