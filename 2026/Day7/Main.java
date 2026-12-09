import java.util.HashMap;

import com.aoc.mylibrary.GaussianElimination;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 7: Lava Flows";
    public static void main(String[] args){
        // Take in the instructions
        String[][] instructions = Library.getStringMatrix(args);

        // Get a solver for each dimension
        GaussianElimination xSolver = new GaussianElimination();
        GaussianElimination ySolver = new GaussianElimination();
        // Convert each instruction into an equation
        for (String[] line : instructions){
            // The coefficients for each instruction's equation
            HashMap<String,Double> coefficients = new HashMap<>();
            // The constant result
            double xConstant = 0;
            double yConstant = 0;
            if (line[2].equals("at")){
                // A is at 0,0
                // 1 * A = 0,0
                coefficients.put(line[0],1.0);
                int[] split = Library.intSplit(line[3],",");
                xConstant = (double)split[0];
                yConstant = (double)split[1];
            }else if (line[2].equals("between")){
                // A is between B and D
                // 2 * A - B - D = 0
                coefficients.put(line[0],2.0);
                coefficients.put(line[3],-1.0);
                coefficients.put(line[5],-1.0);
            }else{
                // A is +10,+10 from B
                // A - B = 10,10
                coefficients.put(line[0],1.0);
                coefficients.put(line[4],-1.0);
                int[] split = Library.intSplit(line[2],",");
                xConstant = (double)split[0];
                yConstant = (double)split[1];
            }
            
            // Add each equation
            xSolver.addEquation(coefficients, xConstant);
            ySolver.addEquation(coefficients, yConstant);
        }

        // Part 1 finds the coordinates of SHOVEL
        String part1 = (long)Math.round(xSolver.get("SHOVEL")) + "," + (long)Math.round(ySolver.get("SHOVEL"));
        // Part 2 finds the coordinates of X
        String part2 = (long)Math.round(xSolver.get("X")) + "," + (long)Math.round(ySolver.get("X"));

        // Print the answer
        Library.print(part1,part2,name);
    }
}