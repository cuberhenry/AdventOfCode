import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class Main {
    final private static String name = "Day 10: Monitoring Station";
    public static void main(String args[]) {
        // The list of all asteroids
        ArrayList<ArrayState> asteroids = Library.getArrayStateList(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // The asteroid that can see the most asteroids
        int tempStationX = 0;
        int tempStationY = 0;
        // The slope of every asteroid from the station
        HashMap<ArrayState,ArrayState> tempSlopes = new HashMap<>();
        // Loop through every asteroid
        for (ArrayState asteroid : asteroids){
            // Get its coordinates
            int x = asteroid.getArray()[0];
            int y = asteroid.getArray()[1];
            // Create a set of slopes that see an asteroid
            HashSet<ArrayState> viewableSlopes = new HashSet<>();
            // The slope of every asteroid from this asteroid
            HashMap<ArrayState,ArrayState> thisSlopes = new HashMap<>();
            // Loop through every asteroid
            for (ArrayState other : asteroids){
                if (other == asteroid){
                    continue;
                }
                // Get its coordinates
                int otherX = other.getArray()[0];
                int otherY = other.getArray()[1];
                // Identify the slope of the line between the two
                int changeX = otherX - x;
                int changeY = otherY - y;
                long gcd = Library.GCD(changeX,changeY);
                changeX /= gcd;
                changeY /= gcd;
                ArrayState slope = new ArrayState(new int[] {changeX,changeY});
                viewableSlopes.add(slope);
                thisSlopes.put(other,slope);
            }
            // Part 1 finds the number of asteroids that the most visible asteroid sees
            // If this is the new best station, save its info
            if (viewableSlopes.size() > part1){
                part1 = viewableSlopes.size();
                tempStationX = x;
                tempStationY = y;
                tempSlopes = thisSlopes;
            }
        }

        // Declare final variables
        final int stationX = tempStationX;
        final int stationY = tempStationY;
        final HashMap<ArrayState,ArrayState> slopes = tempSlopes;
        
        // Part 2 finds the 200th asteroid to get destroyed by the laser
        // Create a list of the asteroids in the order they will be destroyed
        // Each index represents one revolution around the station
        ArrayList<ArrayList<ArrayState>> destroyOrder = new ArrayList<>();
        destroyOrder.add(new ArrayList<>());
        asteroids.remove(new ArrayState(new int[] {stationX,stationY}));

        // Continue until every asteroid is ordered
        while (!asteroids.isEmpty()){
            // Get the first slope
            ArrayState slope = slopes.get(asteroids.getFirst());
            ArrayList<ArrayState> colinear = new ArrayList<>(asteroids.stream().filter(x -> slopes.get(x).equals(slope)).toList());
            asteroids.removeAll(colinear);
            Collections.sort(colinear,(a,b) -> {
                int[] aCoords = a.getArray();
                int distA = Math.abs(aCoords[0]-stationX) + Math.abs(aCoords[1]-stationY);
                int[] bCoords = a.getArray();
                int distB = Math.abs(bCoords[0]-stationX) + Math.abs(bCoords[1]-stationY);
                return Integer.compare(distA,distB);
            });
            for (int i=0; i<colinear.size(); ++i){
                if (i == destroyOrder.size()){
                    destroyOrder.add(new ArrayList<>());
                }
                destroyOrder.get(i).add(colinear.get(i));
            }
        }

        // Find the asteroid at index 199
        int destroy = 199;
        while (destroyOrder.getFirst().size() <= destroy){
            destroy -= destroyOrder.removeFirst().size();
        }
        // Sort that revolution based on angle from the station
        Collections.sort(destroyOrder.getFirst(),(a,b) -> {
            int firstX = a.getArray()[0] - stationX;
            int firstY = -1 * (a.getArray()[1] - stationY);
            int otherX = b.getArray()[0] - stationX;
            int otherY = -1 * (b.getArray()[1] - stationY);
            if (firstX > 0 && otherX < 0){
                return -1;
            }else if (firstX < 0 && otherX > 0){
                return 1;
            }else if (firstX == 0){
                if (firstY > 0){
                    return -1;
                }
                return otherX < 0 ? -1 : 1;
            }else if (otherX == 0){
                if (otherY > 0){
                    return 1;
                }
                return firstX > 0 ? -1 : 1;
            }

            return ((double)firstY)/firstX > ((double)otherY)/otherX ? -1 : 1;
        });

        // Find the one that gets destroyed
        int[] pos = destroyOrder.getFirst().get(destroy).getArray();
        part2 = pos[0] * 100 + pos[1];

        // Print the answer
        Library.print(part1,part2,name);
    }
}